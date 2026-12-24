#pragma once

#include <stdint.h>

// Роль ведущего (как приложение на телефоне). Пока только одна задача:
// найти стабилизатор в эфире и рассказать, что видно.
// Подключение, обход служб и подписка — следующий этап (M1–M2).
// Здесь живёт весь стек Bluetooth платы; ядро протокола его не знает.

namespace vilta {
namespace link {

// UUID служб по моделям (PROTOCOL.md, раздел 2.1) — по ним устройство
// узнаётся ещё до подключения.
extern const char* const kServiceFm200;
extern const char* const kServiceFm300;
extern const char* const kServiceFm210;

// Поднять радио. Повторный вызов ничего не меняет.
void begin();
bool started();

// Вызывать из главного цикла: запускает очередной подход поиска и
// принимает результат. Итог каждого подхода печатает сама.
void poll();

bool scanning();

}  // namespace link
}  // namespace vilta
