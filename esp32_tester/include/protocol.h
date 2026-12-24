#pragma once

#include <stddef.h>
#include <stdint.h>

// Ядро протокола FreeVision VILTA: кадры по 20 байт, теги, номера параметров,
// контрольная сумма. Здесь нет ни Arduino, ни Bluetooth — файл собирается
// и на плате, и на компьютере (среда native в platformio.ini).
// Источник значений — PROTOCOL.md, разделы 3, 4, 5, 6, 11.

namespace vilta {

constexpr size_t kFrameSize = 20;

namespace tag {
constexpr uint8_t kReadRequest = 0x3A;   // 58  телефон: запрос параметра [0x3A][номер]
constexpr uint8_t kReadAnswer = 0xA3;    // 163 устройство: ответ [0xA3][номер][данные…]
constexpr uint8_t kWriteNotice = 0x5A;   // 90  запись параметра либо уведомление об изменении
constexpr uint8_t kState = 0xA5;         // 165 периодическая рассылка состояния и ответ на запись
constexpr uint8_t kStatus = 0x55;        // 85  сообщение о состоянии [0x55][1..14][значение]
constexpr uint8_t kStateCommand = 0x66;  // 102 телефон: команда состояния
constexpr uint8_t kControl = 0x4A;       // 74  телефон: поток управления
constexpr uint8_t kFwGmuStart = 0x5B;    // 91  начало обновления модуля Bluetooth
constexpr uint8_t kFwGmuData = 0x5C;     // 92  данные модуля Bluetooth
constexpr uint8_t kFwMcuStart = 0x5E;    // 94  начало обновления платы управления
constexpr uint8_t kFwMcuData = 0x4C;     // 76  данные платы управления
}  // namespace tag

struct Frame {
  uint8_t bytes[kFrameSize];
};

// Собрать кадр: занулить все 20 байт, затем положить тег, номер и данные.
// Данных длиннее 18 байт не бывает — такой кадр отвергается, а не обрезается.
bool buildFrame(Frame& out, uint8_t tag, uint8_t index,
                const uint8_t* data = nullptr, size_t dataLen = 0);

// Контрольная сумма считается только у ответов с этими номерами — PROTOCOL.md, раздел 6.
bool hasChecksum(uint8_t index);
void setChecksum(Frame& frame);
bool checksumOk(const Frame& frame);

// Многобайтовые числа в кадре идут младшим байтом вперёд.
uint16_t getU16(const Frame& frame, size_t offset);
int16_t getI16(const Frame& frame, size_t offset);
void putU16(Frame& frame, size_t offset, uint16_t value);

// Версия узла — четыре байта, младший компонент первым (PROTOCOL.md, раздел 11).
// Печатается как четыре числа через точку: байты 09 01 00 01 дают "01.00.01.09".
// Возвращает buf.
const char* formatVersion(const Frame& frame, size_t offset, char* buf, size_t bufLen);

}  // namespace vilta
