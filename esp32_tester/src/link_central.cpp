#include "link_central.h"

#include <Arduino.h>
#include <NimBLEDevice.h>

#include <cctype>
#include <cstring>
#include <string>

#include "logger.h"

namespace vilta {
namespace link {

const char* const kServiceFm200 = "18A50001-11A1-49FC-B05B-BE7EDE642DC7";
const char* const kServiceFm300 = "1F050001-9AA7-4B28-A611-E20AF1F9DD79";
const char* const kServiceFm210 = "2DAA0001-B4BB-4D15-9778-54A69AFC8ECF";

namespace {

constexpr uint32_t kScanSeconds = 5;  // длительность одного подхода
constexpr uint32_t kPauseMs = 2000;   // пауза между подходами
constexpr const char* kLocalName = "VILTA-EMU";

bool g_started = false;
bool g_scanning = false;
uint32_t g_nextScanMs = 0;
NimBLEScan* g_scan = nullptr;

// Всего устройств в эфире и сколько из них наши — за весь сеанс.
unsigned g_seenAll = 0;
unsigned g_seenOurs = 0;

// Библиотека печатает UUID строчными буквами, в PROTOCOL.md они прописными.
bool sameUuid(const std::string& left, const char* right) {
  if (left.size() != strlen(right)) return false;
  for (size_t i = 0; i < left.size(); ++i) {
    const unsigned char a = static_cast<unsigned char>(left[i]);
    const unsigned char b = static_cast<unsigned char>(right[i]);
    if (tolower(a) != tolower(b)) return false;
  }
  return true;
}

// Модель по службе из рекламного пакета: узнаём устройство до подключения.
const char* modelByService(const std::string& uuid) {
  if (sameUuid(uuid, kServiceFm200)) return "VILTA-M (FM200)";
  if (sameUuid(uuid, kServiceFm300)) return "VILTA-S/SE (FM300)";
  if (sameUuid(uuid, kServiceFm210)) return "VILTA-M Pro (FM210)";
  return nullptr;
}

class ScanWatch : public NimBLEScanCallbacks {
 public:
  void onResult(const NimBLEAdvertisedDevice* device) override {
    ++g_seenAll;

    const std::string name = device->haveName() ? device->getName() : std::string();
    const bool namedVilta = name.find("VILTA") != std::string::npos;

    const char* model = nullptr;
    std::string service;
    for (uint8_t i = 0; i < device->getServiceUUIDCount(); ++i) {
      const std::string candidate = device->getServiceUUID(i).toString();
      const char* found = modelByService(candidate);
      if (found != nullptr) {
        model = found;
        service = candidate;
        break;
      }
    }

    // Чужие устройства подробно не расписываем, но именованные показываем:
    // если стабилизатор в эфире под другим именем, его надо увидеть.
    if (!namedVilta && model == nullptr) {
      if (!name.empty()) {
        logger::message("[эфир] %s, адрес %s, сигнал %d дБм", name.c_str(),
                        device->getAddress().toString().c_str(), device->getRSSI());
      }
      return;
    }

    ++g_seenOurs;
    logger::message("[найдено] %s", model != nullptr ? model : "устройство с именем VILTA (модель по службе не опознана)");
    logger::message("          адрес %s, сигнал %d дБм",
                    device->getAddress().toString().c_str(), device->getRSSI());
    if (!name.empty()) logger::message("          имя в эфире: %s", name.c_str());
    if (!service.empty()) logger::message("          служба: %s", service.c_str());
  }

  void onScanEnd(const NimBLEScanResults& results, int reason) override {
    (void)reason;
    g_scanning = false;
    g_nextScanMs = millis() + kPauseMs;

    logger::message("--- подход окончен: в эфире устройств %d, наших с начала сеанса %u (всего видно %u) ---",
                    results.getCount(), g_seenOurs, g_seenAll);
  }
};

ScanWatch g_watch;

}  // namespace

void begin() {
  if (g_started) {
    logger::message("радио уже поднято, повторная настройка не нужна");
    return;
  }

  NimBLEDevice::init(kLocalName);
  g_scan = NimBLEDevice::getScan();
  g_scan->setScanCallbacks(&g_watch, false);
  // Активный поиск: устройство отвечает дополнительным пакетом, а в нём
  // обычно и лежит имя. Без него имя часто не видно.
  g_scan->setActiveScan(true);
  g_scan->setInterval(100);
  g_scan->setWindow(99);

  g_started = true;
  g_nextScanMs = millis();

  logger::message("радио готово (имя узла %s), ищу службу %s или имя VILTA...",
                  kLocalName, kServiceFm210);
}

bool started() { return g_started; }

bool scanning() { return g_scanning; }

void poll() {
  if (!g_started || g_scanning) return;

  const uint32_t now = millis();
  if (static_cast<int32_t>(now - g_nextScanMs) < 0) return;

  logger::message("");
  logger::message("--- поиск: служба %s либо имя VILTA..., %u с, активный ---",
                  kServiceFm210, static_cast<unsigned>(kScanSeconds));

  if (g_scan->start(kScanSeconds, false, true)) {
    g_scanning = true;
  } else {
    g_nextScanMs = now + kPauseMs;
    logger::message("поиск не запустился, повтор через %u мс", static_cast<unsigned>(kPauseMs));
  }
}

}  // namespace link
}  // namespace vilta
