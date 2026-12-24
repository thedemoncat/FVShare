// M0: среда, сборка, журнал.
// Здесь же самотест ядра протокола — ошибки в кадрах видно сразу после
// прошивки, ещё до подключения к стабилизатору.
// Поиск устройства и подписка на уведомления — следующий этап (M1–M2).

#include <Arduino.h>

#include "link_central.h"
#include "logger.h"
#include "notes.h"
#include "protocol.h"
#include "session.h"

using namespace vilta;

namespace {

Session g_session;

// Монитор может быть подключён позже платы: тогда журнал открывается на уже
// работающем устройстве. Держим признак, чтобы напечатать отчёт при подключении.
bool g_hostWasConnected = false;

void reportSelfTest() {
  logger::message("--- самотест ядра протокола ---");

  Frame request;
  buildFrame(request, tag::kReadRequest, 26);
  logger::frame("тест", request, 0);

  Frame answer;
  buildFrame(answer, tag::kReadAnswer, 28);
  answer.bytes[2] = 0xC8;
  answer.bytes[3] = 0x64;
  setChecksum(answer);
  logger::frame("тест", answer, 0);
  logger::message("контрольная сумма ответа 28: %s",
                  checksumOk(answer) ? "сходится" : "НЕ сходится");

  answer.bytes[4] ^= 0x01;  // один байт испорчен — сумма обязана перестать сходиться
  logger::message("после порчи байта: %s",
                  checksumOk(answer) ? "сходится — ошибка!" : "не сходится — верно");

  size_t known = 0;
  knownParams(known);
  logger::message("номеров в таблице расшифровок: %u", static_cast<unsigned>(known));

  // Пример разбора версии по параметру 26: ожидаем плату управления FM210.
  char version[16];
  Frame versionFrame;
  buildFrame(versionFrame, tag::kReadAnswer, 26);
  versionFrame.bytes[6] = 0x03;
  versionFrame.bytes[7] = 0x00;
  versionFrame.bytes[8] = 0x00;
  versionFrame.bytes[9] = 0x01;
  logger::message("пример разбора версии платы управления: %s",
                  formatVersion(versionFrame, 6, version, sizeof(version)));
}

// Показывает, в каком порядке уйдут кадры при запуске. Ответы подставлены
// нарочно — так видно всю очередь целиком, не дожидаясь устройства.
void reportStartupQueue() {
  g_session.reset();
  g_session.queueStartup();

  logger::message("--- очередь запуска, пауза %u мс между кадрами ---",
                  static_cast<unsigned>(Session::kGapMs));

  Frame out;
  bool needEcho = false;
  Frame echo;
  uint32_t nowMs = 0;
  unsigned step = 0;

  while (g_session.poll(nowMs, out)) {
    ++step;
    logger::message("  %2u) кадр 0x%02X, номер %u — %s", step,
                    static_cast<unsigned>(out.bytes[0]),
                    static_cast<unsigned>(out.bytes[1]), paramName(out.bytes[1]));

    Frame fakeAnswer;
    buildFrame(fakeAnswer, tag::kReadAnswer, out.bytes[1]);
    g_session.onFrame(fakeAnswer, nowMs, needEcho, echo);
    nowMs += Session::kGapMs;
  }

  logger::message("всего кадров в очереди запуска: %u", step);
}

}  // namespace

void reportStartup() {
  logger::message("");
  logger::message("=== VILTA-M Pro (FM210): эмулятор телефона на ESP32-S3 ===");
  logger::message("плата: ESP32-S3-DevKitC-1 N16R8, 16 МБ флеш, 8 МБ PSRAM");
  logger::message("сборка: %s %s, журнал: USB (CDC), 115200", __DATE__, __TIME__);
  logger::message("этап M0 — среда, сборка, журнал");

  reportSelfTest();
  reportStartupQueue();

  logger::message("журнал готов. Следующий этап M1–M2: поиск FM210 и подписка");
}

void setup() {
  logger::begin(115200);
  reportStartup();
}

void loop() {
  // Радио поднимаем и поиск начинаем только когда к плате подключён журнал:
  // иначе первые секунды опыта уходят в никуда и их не видно.
  const bool hostConnected = static_cast<bool>(Serial);
  if (hostConnected && !g_hostWasConnected) {
    reportStartup();
    link::begin();
  }
  if (hostConnected && link::started()) {
    link::poll();
  }
  g_hostWasConnected = hostConnected;

  // На следующих этапах здесь же появится приём рассылки 0xA5 и ответ-эхо на кадр 0x5A.
  delay(50);
}
