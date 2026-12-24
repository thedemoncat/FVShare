#pragma once

#include "protocol.h"

#include <stddef.h>
#include <stdint.h>

// Журнал: время, направление, все 20 байт в шестнадцатеричном виде и
// расшифровка по таблице тегов и номеров. На плате печатает в порт,
// на компьютере — в поток вывода.

namespace vilta {
namespace logger {

void begin(unsigned long baud);

// Форматированная строка с переводом строки в конце. Формат — как у printf,
// но разумно держаться простых мест (%s, %u, %lu, %02X).
void message(const char* format, ...);

// Кадр целиком: время, стрелка направления, 20 байт, расшифровка.
void frame(const char* direction, const Frame& f, uint32_t nowMs);

}  // namespace logger
}  // namespace vilta
