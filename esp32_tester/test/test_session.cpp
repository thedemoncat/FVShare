#include <unity.h>

#include "notes.h"
#include "session.h"

using namespace vilta;

namespace {

Frame answerFor(uint8_t index) {
  Frame frame;
  buildFrame(frame, tag::kReadAnswer, index);
  return frame;
}

Frame stateFrame(uint8_t index) {
  Frame frame;
  buildFrame(frame, tag::kState, index);
  return frame;
}

}  // namespace

// Порядок очереди запуска и пауза между кадрами — то, что повторяет приложение.
void test_startup_order_and_gap() {
  Session session;
  session.reset();
  session.queueStartup();

  const uint8_t expected[] = {26, 27, 28, 29, 30, 37, 58, 59};
  const size_t count = sizeof(expected) / sizeof(expected[0]);

  Frame out;
  bool needEcho = false;
  Frame echo;
  uint32_t nowMs = 0;

  for (size_t i = 0; i < count; ++i) {
    TEST_ASSERT_TRUE(session.poll(nowMs, out));
    TEST_ASSERT_EQUAL_UINT8(tag::kReadRequest, out.bytes[0]);
    TEST_ASSERT_EQUAL_UINT8(expected[i], out.bytes[1]);

    // ответа нет — следующий кадр не уходит
    TEST_ASSERT_FALSE(session.poll(nowMs + 10, out));

    session.onFrame(answerFor(expected[i]), nowMs + 20, needEcho, echo);
    TEST_ASSERT_FALSE(needEcho);

    // пауза 50 мс: сразу после ответа слать нельзя
    TEST_ASSERT_FALSE(session.poll(nowMs + 60, out));

    nowMs += 70;  // 20 мс до ответа плюс 50 мс паузы
  }

  TEST_ASSERT_FALSE(session.poll(nowMs + 1000, out));
  TEST_ASSERT_FALSE(session.busy());
  TEST_ASSERT_EQUAL_UINT(count, session.resultCount());
  TEST_ASSERT_TRUE(session.result(0).answered);
  TEST_ASSERT_EQUAL_UINT8(26, session.result(0).index);
}

// Устройство молчит: запрос повторяется, потом фиксируется молчание.
void test_silent_device_repeats_then_gives_up() {
  Session session;
  session.reset();
  session.queueRead(26);

  Frame out;
  TEST_ASSERT_TRUE(session.poll(0, out));     // попытка 1
  TEST_ASSERT_FALSE(session.poll(200, out));
  TEST_ASSERT_TRUE(session.poll(320, out));   // попытка 2 после 300 мс
  TEST_ASSERT_TRUE(session.poll(620, out));   // попытка 3
  TEST_ASSERT_FALSE(session.poll(930, out));  // попытки исчерпаны

  TEST_ASSERT_FALSE(session.busy());
  TEST_ASSERT_EQUAL_UINT(1, session.resultCount());
  TEST_ASSERT_EQUAL_UINT8(26, session.result(0).index);
  TEST_ASSERT_FALSE(session.result(0).answered);
  TEST_ASSERT_EQUAL_UINT8(3, session.result(0).attempts);
}

// Ответ на чужой номер не закрывает ожидание своего.
void test_answer_for_another_number_does_not_finish_the_wait() {
  Session session;
  session.reset();
  session.queueRead(26);

  Frame out;
  bool needEcho = false;
  Frame echo;

  TEST_ASSERT_TRUE(session.poll(0, out));
  session.onFrame(answerFor(27), 10, needEcho, echo);
  TEST_ASSERT_FALSE(session.poll(100, out));
  TEST_ASSERT_EQUAL_UINT(0, session.resultCount());
  TEST_ASSERT_EQUAL_UINT(1, session.unsolicitedCount());

  session.onFrame(answerFor(26), 120, needEcho, echo);
  TEST_ASSERT_EQUAL_UINT(1, session.resultCount());
  TEST_ASSERT_TRUE(session.result(0).answered);
  TEST_ASSERT_EQUAL_UINT8(26, session.result(0).index);
  TEST_ASSERT_NOT_NULL(session.findResult(26));
  TEST_ASSERT_NULL(session.findResult(99));
}

// Обязательный ответ-эхо: тот же кадр, но первый байт 0xA5.
void test_echo_on_write_notice() {
  Session session;
  session.reset();

  Frame incoming;
  buildFrame(incoming, tag::kWriteNotice, 9);
  incoming.bytes[2] = 0x3C;
  incoming.bytes[3] = 0x3C;
  incoming.bytes[4] = 0x3C;

  bool needEcho = false;
  Frame echo;
  session.onFrame(incoming, 1000, needEcho, echo);

  TEST_ASSERT_TRUE(needEcho);
  TEST_ASSERT_EQUAL_UINT8(tag::kState, echo.bytes[0]);
  for (size_t i = 1; i < kFrameSize; ++i) {
    TEST_ASSERT_EQUAL_UINT8(incoming.bytes[i], echo.bytes[i]);
  }
  TEST_ASSERT_EQUAL_UINT(1, session.unsolicitedCount());
}

// Кадры рассылки, пришедшие сами, сохраняются; старые вытесняются новыми.
void test_unsolicited_frames_are_stored() {
  Session session;
  session.reset();

  bool needEcho = false;
  Frame echo;
  for (uint32_t i = 0; i < 20; ++i) {
    session.onFrame(stateFrame(static_cast<uint8_t>(i + 1)), i * 100, needEcho, echo);
  }

  TEST_ASSERT_EQUAL_UINT(20, session.unsolicitedCount());
  TEST_ASSERT_EQUAL_UINT(Session::kUnsolicitedCapacity, session.unsolicitedStored());
  TEST_ASSERT_FALSE(needEcho);  // 0xA5 эха не требует
  TEST_ASSERT_EQUAL_UINT8(5, session.unsolicited(0).bytes[1]);   // самый старый из сохранённых
  TEST_ASSERT_EQUAL_UINT8(20, session.unsolicited(15).bytes[1]);
  TEST_ASSERT_EQUAL_UINT32(0, session.unsolicitedTime(0));
}

// Полный дамп всех известных номеров помещается в очередь и проходится целиком.
void test_full_dump_fits_the_queue() {
  Session session;
  session.reset();
  session.queueFullDump();

  size_t known = 0;
  knownParams(known);
  TEST_ASSERT_EQUAL_UINT(known, session.pending());

  Frame out;
  bool needEcho = false;
  Frame echo;
  uint32_t nowMs = 0;

  for (size_t i = 0; i < known; ++i) {
    TEST_ASSERT_TRUE(session.poll(nowMs, out));
    session.onFrame(answerFor(out.bytes[1]), nowMs, needEcho, echo);
    nowMs += Session::kGapMs;
  }

  TEST_ASSERT_EQUAL_UINT(known, session.resultCount());
  TEST_ASSERT_FALSE(session.busy());
}

// Поток управления: четыре числа по два байта, младший байт первым.
void test_control_frame_layout() {
  Session session;
  session.reset();
  TEST_ASSERT_TRUE(session.queueControl(0x0001, 0x0002, 0x1234, 0xFFFE));

  Frame out;
  TEST_ASSERT_TRUE(session.poll(0, out));
  TEST_ASSERT_EQUAL_UINT8(tag::kControl, out.bytes[0]);
  TEST_ASSERT_EQUAL_UINT8(1, out.bytes[1]);
  TEST_ASSERT_EQUAL_UINT16(0x0001, getU16(out, 2));
  TEST_ASSERT_EQUAL_UINT16(0x0002, getU16(out, 4));
  TEST_ASSERT_EQUAL_UINT16(0x1234, getU16(out, 6));
  TEST_ASSERT_EQUAL_UINT16(0xFFFE, getU16(out, 8));
  TEST_ASSERT_EQUAL_UINT8(0, out.bytes[10]);
}
