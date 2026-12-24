#include <unity.h>

#include "notes.h"
#include "protocol.h"

using namespace vilta;

namespace {

Frame answerFor(uint8_t index) {
  Frame frame;
  buildFrame(frame, tag::kReadAnswer, index);
  return frame;
}

}  // namespace

void test_frame_is_20_bytes_with_zero_tail() {
  Frame frame;
  TEST_ASSERT_TRUE(buildFrame(frame, tag::kReadRequest, 26));
  TEST_ASSERT_EQUAL_UINT8(0x3A, frame.bytes[0]);
  TEST_ASSERT_EQUAL_UINT8(26, frame.bytes[1]);
  for (size_t i = 2; i < kFrameSize; ++i) {
    TEST_ASSERT_EQUAL_UINT8(0, frame.bytes[i]);
  }
}

void test_frame_keeps_data_and_zeroes_the_rest() {
  Frame frame;
  const uint8_t data[3] = {0xAA, 0xBB, 0xCC};
  TEST_ASSERT_TRUE(buildFrame(frame, tag::kWriteNotice, 9, data, sizeof(data)));
  TEST_ASSERT_EQUAL_UINT8_ARRAY(data, frame.bytes + 2, sizeof(data));
  for (size_t i = 5; i < kFrameSize; ++i) {
    TEST_ASSERT_EQUAL_UINT8(0, frame.bytes[i]);
  }
}

void test_too_long_data_is_refused() {
  Frame frame;
  uint8_t data[19] = {0};
  TEST_ASSERT_TRUE(buildFrame(frame, tag::kReadRequest, 4, data, 18));
  TEST_ASSERT_FALSE(buildFrame(frame, tag::kReadRequest, 4, data, 19));
}

void test_checksum_matches_the_frame() {
  Frame frame = answerFor(28);
  frame.bytes[2] = 0xC8;
  frame.bytes[3] = 0x64;
  setChecksum(frame);
  TEST_ASSERT_TRUE(checksumOk(frame));

  frame.bytes[4] ^= 0x01;
  TEST_ASSERT_FALSE(checksumOk(frame));
}

void test_checksum_only_for_listed_numbers() {
  TEST_ASSERT_TRUE(hasChecksum(28));
  TEST_ASSERT_TRUE(hasChecksum(29));
  TEST_ASSERT_TRUE(hasChecksum(30));
  TEST_ASSERT_TRUE(hasChecksum(37));
  TEST_ASSERT_FALSE(hasChecksum(26));
  TEST_ASSERT_FALSE(hasChecksum(31));
}

void test_version_is_printed_low_component_first() {
  Frame frame = answerFor(26);
  // ожидаемые версии FM210: плата управления 01.00.00.03
  frame.bytes[6] = 0x03;
  frame.bytes[7] = 0x00;
  frame.bytes[8] = 0x00;
  frame.bytes[9] = 0x01;
  char buffer[16];
  TEST_ASSERT_EQUAL_STRING("01.00.00.03", formatVersion(frame, 6, buffer, sizeof(buffer)));

  // модуль Bluetooth 01.00.00.27
  frame.bytes[14] = 0x27;
  frame.bytes[15] = 0x00;
  frame.bytes[16] = 0x00;
  frame.bytes[17] = 0x01;
  TEST_ASSERT_EQUAL_STRING("01.00.00.27", formatVersion(frame, 14, buffer, sizeof(buffer)));

  // пример из PROTOCOL.md: байты 09 01 00 01 дают 01.00.01.09
  frame.bytes[2] = 0x09;
  frame.bytes[3] = 0x01;
  frame.bytes[4] = 0x00;
  frame.bytes[5] = 0x01;
  TEST_ASSERT_EQUAL_STRING("01.00.01.09", formatVersion(frame, 2, buffer, sizeof(buffer)));
}

void test_numbers_are_little_endian() {
  Frame frame = answerFor(33);
  putU16(frame, 2, 0x1234);
  TEST_ASSERT_EQUAL_UINT8(0x34, frame.bytes[2]);
  TEST_ASSERT_EQUAL_UINT8(0x12, frame.bytes[3]);
  TEST_ASSERT_EQUAL_UINT16(0x1234, getU16(frame, 2));

  putU16(frame, 4, static_cast<uint16_t>(-300));  // значения со знаком
  TEST_ASSERT_EQUAL_INT16(-300, getI16(frame, 4));
}

void test_notes_cover_known_numbers() {
  TEST_ASSERT_EQUAL_STRING("версии прошивок узлов", paramName(26));
  TEST_ASSERT_EQUAL_STRING("состояние активации", paramName(58));
  TEST_ASSERT_EQUAL_STRING("название неизвестно", paramName(45));
  TEST_ASSERT_EQUAL_STRING("рассылка состояния", tagName(tag::kState));
  TEST_ASSERT_EQUAL_STRING("неизвестный тег", tagName(0x01));

  size_t count = 0;
  const uint8_t* indexes = knownParams(count);
  TEST_ASSERT_NOT_NULL(indexes);
  TEST_ASSERT_GREATER_THAN(0, static_cast<int>(count));
  TEST_ASSERT_EQUAL_UINT8(4, indexes[0]);  // таблица начинается с номера 4
}
