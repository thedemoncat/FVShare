#include "protocol.h"

#include <stdio.h>

namespace vilta {
namespace {

constexpr uint8_t kChecksumParams[] = {28, 29, 30, 37};

void zeroFrame(Frame& frame) {
  for (size_t i = 0; i < kFrameSize; ++i) frame.bytes[i] = 0;
}

}  // namespace

bool buildFrame(Frame& out, uint8_t tag, uint8_t index,
                const uint8_t* data, size_t dataLen) {
  if (dataLen > kFrameSize - 2) return false;

  zeroFrame(out);
  out.bytes[0] = tag;
  out.bytes[1] = index;
  for (size_t i = 0; i < dataLen; ++i) out.bytes[2 + i] = data[i];
  return true;
}

bool hasChecksum(uint8_t index) {
  for (uint8_t known : kChecksumParams) {
    if (known == index) return true;
  }
  return false;
}

void setChecksum(Frame& frame) {
  uint32_t sum = 0;
  for (size_t i = 0; i < 18; ++i) sum += frame.bytes[i];
  frame.bytes[18] = static_cast<uint8_t>(sum & 0xFF);
  frame.bytes[19] = static_cast<uint8_t>((sum >> 8) & 0xFF);
}

bool checksumOk(const Frame& frame) {
  uint32_t sum = 0;
  for (size_t i = 0; i < 18; ++i) sum += frame.bytes[i];
  const uint32_t declared = static_cast<uint32_t>(frame.bytes[18]) |
                            (static_cast<uint32_t>(frame.bytes[19]) << 8);
  return sum == declared;
}

uint16_t getU16(const Frame& frame, size_t offset) {
  if (offset + 1 >= kFrameSize) return 0;
  return static_cast<uint16_t>(frame.bytes[offset]) |
         static_cast<uint16_t>(static_cast<uint16_t>(frame.bytes[offset + 1]) << 8);
}

int16_t getI16(const Frame& frame, size_t offset) {
  return static_cast<int16_t>(getU16(frame, offset));
}

void putU16(Frame& frame, size_t offset, uint16_t value) {
  if (offset + 1 >= kFrameSize) return;
  frame.bytes[offset] = static_cast<uint8_t>(value & 0xFF);
  frame.bytes[offset + 1] = static_cast<uint8_t>((value >> 8) & 0xFF);
}

const char* formatVersion(const Frame& frame, size_t offset, char* buf, size_t bufLen) {
  if (offset + 4 > kFrameSize) {
    snprintf(buf, bufLen, "--");
    return buf;
  }
  // младший компонент лежит первым, поэтому на печать идут байты в обратном порядке
  snprintf(buf, bufLen, "%02u.%02u.%02u.%02u",
           frame.bytes[offset + 3], frame.bytes[offset + 2],
           frame.bytes[offset + 1], frame.bytes[offset]);
  return buf;
}

}  // namespace vilta
