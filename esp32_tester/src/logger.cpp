#include "logger.h"

#include "notes.h"

#include <stdarg.h>
#include <stdio.h>

#ifdef ARDUINO
#include <Arduino.h>
#endif

namespace vilta {
namespace logger {
namespace {

void write(const char* text) {
#ifdef ARDUINO
  Serial.print(text);
#else
  fputs(text, stdout);
#endif
}

}  // namespace

void begin(unsigned long baud) {
#ifdef ARDUINO
  Serial.begin(baud);
  delay(200);  // дать порту открыться, иначе первые строки теряются
#else
  (void)baud;
#endif
}

void message(const char* format, ...) {
  char buffer[192];
  va_list args;
  va_start(args, format);
  vsnprintf(buffer, sizeof(buffer), format, args);
  va_end(args);

  write(buffer);
  write("\n");
}

void frame(const char* direction, const Frame& f, uint32_t nowMs) {
  char hexText[kFrameSize * 3 + 1];
  for (size_t i = 0; i < kFrameSize; ++i) {
    snprintf(hexText + i * 3, 4, "%02X ", f.bytes[i]);
  }
  hexText[kFrameSize * 3] = '\0';

  const uint8_t tagByte = f.bytes[0];
  const uint8_t index = f.bytes[1];

  if (tagByte == tag::kStatus) {
    message("[%8lu мс] %s %s| %s, код %u", static_cast<unsigned long>(nowMs),
            direction, hexText, tagName(tagByte), static_cast<unsigned>(index));
    return;
  }

  if (tagByte == tag::kReadRequest || tagByte == tag::kReadAnswer ||
      tagByte == tag::kWriteNotice || tagByte == tag::kState) {
    message("[%8lu мс] %s %s| %s, номер %u — %s", static_cast<unsigned long>(nowMs),
            direction, hexText, tagName(tagByte), static_cast<unsigned>(index),
            paramName(index));
    return;
  }

  message("[%8lu мс] %s %s| %s", static_cast<unsigned long>(nowMs), direction,
          hexText, tagName(tagByte));
}

}  // namespace logger
}  // namespace vilta
