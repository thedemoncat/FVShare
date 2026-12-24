#include "session.h"

#include "notes.h"

namespace vilta {
namespace {

// Сравнение моментов времени на uint32: переживает переход через переполнение.
bool reached(uint32_t nowMs, uint32_t whenMs) {
  return static_cast<int32_t>(nowMs - whenMs) >= 0;
}

void zeroFrame(Frame& frame) {
  for (size_t i = 0; i < kFrameSize; ++i) frame.bytes[i] = 0;
}

}  // namespace

void Session::reset() {
  head_ = 0;
  count_ = 0;
  awaiting_ = false;
  attempts_ = 0;
  deadlineMs_ = 0;
  nextAllowedMs_ = 0;
  resultCount_ = 0;
  unsolicitedStored_ = 0;
  unsolicitedTotal_ = 0;
  unsolicitedNext_ = 0;
}

void Session::enqueue(const Request& request) {
  if (count_ >= kQueueCapacity) return;
  queue_[(head_ + count_) % kQueueCapacity] = request;
  ++count_;
}

void Session::queueRead(uint8_t index) {
  Request request;
  request.kind = RequestKind::Read;
  request.index = index;
  if (!buildFrame(request.frame, tag::kReadRequest, index)) return;
  enqueue(request);
}

void Session::queueReads(const uint8_t* indexes, size_t count) {
  for (size_t i = 0; i < count; ++i) queueRead(indexes[i]);
}

void Session::queueStartup() {
  // Главный экран приложения: набор {28, 29, 30, 37, 58, 59}.
  static const uint8_t kMainScreen[] = {28, 29, 30, 37, 58, 59};
  queueRead(26);  // версии прошивок узлов
  queueRead(27);  // версия протокола, код изделия, MAC-адрес
  queueReads(kMainScreen, sizeof(kMainScreen));
}

void Session::queueFullDump() {
  size_t count = 0;
  const uint8_t* indexes = knownParams(count);
  queueReads(indexes, count);
}

bool Session::queueWrite(uint8_t index, const uint8_t* data, size_t dataLen) {
  Request request;
  request.kind = RequestKind::Write;
  request.index = index;
  if (!buildFrame(request.frame, tag::kWriteNotice, index, data, dataLen)) return false;
  enqueue(request);
  return true;
}

bool Session::queueControl(uint16_t handleX, uint16_t handleY,
                           uint16_t followX, uint16_t followY) {
  Request request;
  request.kind = RequestKind::Control;
  request.index = 1;
  if (!buildFrame(request.frame, tag::kControl, request.index)) return false;
  putU16(request.frame, 2, handleX);
  putU16(request.frame, 4, handleY);
  putU16(request.frame, 6, followX);
  putU16(request.frame, 8, followY);
  enqueue(request);
  return true;
}

bool Session::poll(uint32_t nowMs, Frame& out) {
  if (awaiting_) {
    if (!reached(nowMs, deadlineMs_)) return false;

    if (attempts_ < kMaxAttempts) {
      out = current_.frame;  // повтор: устройство не ответило в срок
      ++attempts_;
      deadlineMs_ = nowMs + kAnswerTimeoutMs;
      nextAllowedMs_ = nowMs + kGapMs;
      return true;
    }

    finishCurrent(nullptr, nowMs, false);  // ответа нет — фиксируем молчание
  }

  if (count_ == 0) return false;
  if (!reached(nowMs, nextAllowedMs_)) return false;

  current_ = queue_[head_];
  head_ = (head_ + 1) % kQueueCapacity;
  --count_;

  out = current_.frame;
  attempts_ = 1;
  awaiting_ = true;
  deadlineMs_ = nowMs + kAnswerTimeoutMs;
  return true;
}

void Session::finishCurrent(const Frame* answer, uint32_t nowMs, bool checksumBad) {
  if (current_.kind == RequestKind::Read && resultCount_ < kResultCapacity) {
    ParamResult& entry = results_[resultCount_++];
    entry.index = current_.index;
    entry.attempts = attempts_;
    entry.answered = (answer != nullptr);
    entry.checksumBad = checksumBad;
    if (answer != nullptr) {
      entry.answer = *answer;
    } else {
      zeroFrame(entry.answer);
    }
  }

  awaiting_ = false;
  nextAllowedMs_ = nowMs + kGapMs;
}

void Session::onFrame(const Frame& in, uint32_t nowMs, bool& echoNeeded, Frame& echo) {
  echoNeeded = false;
  const uint8_t tagByte = in.bytes[0];
  const uint8_t index = in.bytes[1];

  // Обязательный ответ-эхо на кадр 0x5A от устройства: тот же кадр с первым байтом 0xA5.
  if (tagByte == tag::kWriteNotice) {
    echo = in;
    echo.bytes[0] = tag::kState;
    echoNeeded = true;
  }

  if (tagByte == tag::kReadAnswer) {
    if (awaiting_ && current_.kind == RequestKind::Read && current_.index == index) {
      const bool checksumBad = hasChecksum(index) && !checksumOk(in);
      finishCurrent(&in, nowMs, checksumBad);
      return;
    }
    storeUnsolicited(in, nowMs);  // ответ не на наш запрос
    return;
  }

  if (tagByte == tag::kState || tagByte == tag::kStatus) {
    // 0xA5 подтверждает запись параметра с тем же номером, а поток управления —
    // любым кадром состояния: он и так идёт сам десять раз в секунду.
    const bool confirms =
        awaiting_ && (current_.kind == RequestKind::Control ||
                      (current_.kind == RequestKind::Write && current_.index == index));
    if (confirms) finishCurrent(nullptr, nowMs, false);
    storeUnsolicited(in, nowMs);
    return;
  }

  storeUnsolicited(in, nowMs);
}

const ParamResult* Session::findResult(uint8_t index) const {
  for (size_t i = 0; i < resultCount_; ++i) {
    if (results_[i].index == index) return &results_[i];
  }
  return nullptr;
}

void Session::storeUnsolicited(const Frame& frame, uint32_t nowMs) {
  unsolicited_[unsolicitedNext_].atMs = nowMs;
  unsolicited_[unsolicitedNext_].frame = frame;
  unsolicitedNext_ = (unsolicitedNext_ + 1) % kUnsolicitedCapacity;
  if (unsolicitedStored_ < kUnsolicitedCapacity) ++unsolicitedStored_;
  ++unsolicitedTotal_;
}

size_t Session::firstStored() const {
  return (unsolicitedStored_ < kUnsolicitedCapacity) ? 0 : unsolicitedNext_;
}

const Frame& Session::unsolicited(size_t i) const {
  return unsolicited_[(firstStored() + i) % kUnsolicitedCapacity].frame;
}

uint32_t Session::unsolicitedTime(size_t i) const {
  return unsolicited_[(firstStored() + i) % kUnsolicitedCapacity].atMs;
}

}  // namespace vilta
