#include "notes.h"

#include "protocol.h"

namespace vilta {
namespace {

struct Note {
  uint8_t index;
  const char* name;
};

// Номера — по PROTOCOL.md, раздел 5. Номера 34–48 и 50–57 в приложении
// не разбираются, поэтому в таблице их нет: молчание по ним — нормально.
const Note kNotes[] = {
    {4, "сброс к заводским настройкам"},
    {5, "режим слежения"},
    {9, "скорость слежения, три оси"},
    {10, "зона нечувствительности слежения, три оси"},
    {11, "тонкая подстройка углов, три оси"},
    {12, "мёртвая зона ручки, три оси"},
    {13, "скорость ручки, три оси"},
    {14, "кривая чувствительности ручки, три оси"},
    {15, "ориентация ручки"},
    {16, "сон моторов"},
    {17, "тихий режим"},
    {18, "ручной режим"},
    {19, "автоспуск"},
    {20, "сброс положения"},
    {21, "режим селфи"},
    {22, "проверка наличия телефона"},
    {23, "калибровка"},
    {24, "зарядка телефона"},
    {25, "контекстный режим"},
    {26, "версии прошивок узлов"},
    {27, "версия протокола, код изделия, MAC-адрес"},
    {28, "основные настройки одним кадром"},
    {29, "переключатели одним кадром"},
    {30, "состояние батареи (подробно)"},
    {32, "выход моторов, три оси"},
    {33, "текущие углы, три оси"},
    {37, "настройки по крену, опция FN, функция колеса"},
    {49, "крен или калейдоскоп"},
    {58, "состояние активации"},
    {59, "серийный номер"},
    {86, "функция колеса или фокуса"},
    {87, "переключение на камеру по умолчанию"},
};

struct TagNote {
  uint8_t tag;
  const char* name;
};

const TagNote kTags[] = {
    {tag::kReadRequest, "запрос параметра"},
    {tag::kReadAnswer, "ответ на запрос"},
    {tag::kWriteNotice, "запись параметра или уведомление"},
    {tag::kState, "рассылка состояния"},
    {tag::kStatus, "сообщение о состоянии"},
    {tag::kStateCommand, "команда состояния"},
    {tag::kControl, "поток управления"},
    {tag::kFwGmuStart, "обновление модуля Bluetooth: начало"},
    {tag::kFwGmuData, "обновление модуля Bluetooth: данные"},
    {tag::kFwMcuStart, "обновление платы управления: начало"},
    {tag::kFwMcuData, "обновление платы управления: данные"},
};

}  // namespace

const char* paramName(uint8_t index) {
  for (const Note& note : kNotes) {
    if (note.index == index) return note.name;
  }
  return "название неизвестно";
}

const char* tagName(uint8_t tag) {
  for (const TagNote& note : kTags) {
    if (note.tag == tag) return note.name;
  }
  return "неизвестный тег";
}

const uint8_t* knownParams(size_t& count) {
  static uint8_t indexes[sizeof(kNotes) / sizeof(kNotes[0])];
  count = sizeof(kNotes) / sizeof(kNotes[0]);
  for (size_t i = 0; i < count; ++i) indexes[i] = kNotes[i].index;
  return indexes;
}

}  // namespace vilta
