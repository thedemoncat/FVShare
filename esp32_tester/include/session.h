#pragma once

#include "protocol.h"

#include <stddef.h>
#include <stdint.h>

// Сценарий обмена: очередь запросов, ожидание ответов, разбор входящих кадров.
// Повторяет поведение приложения, чтобы устройство вело себя привычно.
// Время передаётся снаружи (на плате — millis), поэтому сценарий проверяется
// на компьютере без платы и без радио.

namespace vilta {

enum class RequestKind : uint8_t {
  Read,      // [0x3A][номер] — прочитать параметр
  Write,     // [0x5A][номер][данные] — записать параметр
  Control,   // [0x4A][1][четыре числа по 2 байта] — поток управления
};

// Результат по одному запрошенному номеру — из этого складывается таблица «номер → ответ».
struct ParamResult {
  uint8_t index = 0;
  uint8_t attempts = 0;
  bool answered = false;     // устройство ответило
  bool checksumBad = false;  // ответ пришёл, но контрольная сумма не сошлась
  Frame answer{};
};

class Session {
 public:
  // Пауза между кадрами и ожидание ответа — как в приложении (PROTOCOL.md, раздел 7).
  static constexpr uint32_t kGapMs = 50;
  static constexpr uint32_t kAnswerTimeoutMs = 300;
  static constexpr uint8_t kMaxAttempts = 3;

  static constexpr size_t kQueueCapacity = 40;
  static constexpr size_t kResultCapacity = 40;
  static constexpr size_t kUnsolicitedCapacity = 16;

  void reset();

  // Очередь запуска: версии узлов и опознавание, затем набор главного экрана —
  // {28, 29, 30, 37, 58, 59}. Кадры уходят по одному, с паузой kGapMs.
  void queueStartup();

  // Полный дамп всех известных номеров (этап M4).
  void queueFullDump();

  void queueReads(const uint8_t* indexes, size_t count);
  void queueRead(uint8_t index);

  // Данных длиннее 18 байт не бывает — такой запрос не ставится в очередь.
  bool queueWrite(uint8_t index, const uint8_t* data, size_t dataLen);
  bool queueControl(uint16_t handleX, uint16_t handleY, uint16_t followX, uint16_t followY);

  bool busy() const { return count_ > 0 || awaiting_; }
  size_t pending() const { return count_; }

  // Что отправить прямо сейчас. false — пока рано: ждём ответа или не вышла пауза.
  bool poll(uint32_t nowMs, Frame& out);

  // Принять входящий кадр. Если устройство прислало 0x5A, echoNeeded = true,
  // а в echo лежит обязательный ответ тем же кадром с первым байтом 0xA5.
  void onFrame(const Frame& in, uint32_t nowMs, bool& echoNeeded, Frame& echo);

  // Результаты по запрошенным номерам — в порядке запросов.
  size_t resultCount() const { return resultCount_; }
  const ParamResult& result(size_t i) const { return results_[i]; }
  const ParamResult* findResult(uint8_t index) const;

  // Всё, что устройство прислало само (0xA5, 0x55) или не по нашему запросу.
  size_t unsolicitedCount() const { return unsolicitedTotal_; }   // всего принято
  size_t unsolicitedStored() const { return unsolicitedStored_; }  // из них сохранено
  const Frame& unsolicited(size_t i) const;   // i = 0 — самый старый из сохранённых
  uint32_t unsolicitedTime(size_t i) const;

 private:
  struct Request {
    RequestKind kind;
    uint8_t index;
    Frame frame;
  };

  struct Stored {
    uint32_t atMs;
    Frame frame;
  };

  void enqueue(const Request& request);
  void finishCurrent(const Frame* answer, uint32_t nowMs, bool checksumBad);
  void storeUnsolicited(const Frame& frame, uint32_t nowMs);
  size_t firstStored() const;

  Request queue_[kQueueCapacity];
  size_t head_ = 0;
  size_t count_ = 0;

  Request current_{};
  bool awaiting_ = false;
  uint8_t attempts_ = 0;
  uint32_t deadlineMs_ = 0;
  uint32_t nextAllowedMs_ = 0;

  ParamResult results_[kResultCapacity];
  size_t resultCount_ = 0;

  Stored unsolicited_[kUnsolicitedCapacity];
  size_t unsolicitedStored_ = 0;
  size_t unsolicitedTotal_ = 0;
  size_t unsolicitedNext_ = 0;
};

}  // namespace vilta
