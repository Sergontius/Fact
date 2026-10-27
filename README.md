FactsEverything

Современное Android-приложение на Kotlin + Jetpack Compose. Проект демонстрирует архитектуру с Hilt DI, простым репозиторием фактов, а также реализованные функции истории просмотров и избранного с полноценным UI и пояснениями в коде.

Технологии
- Kotlin, Coroutines/Flow
- Jetpack Compose (Material 3)
- Hilt (DI)
- Navigation Compose

Архитектура каталогов
- `app/src/main/java/com/example/factseverything`
  - `model/` — доменные модели `Category`, `Fact`.
  - `data/repository/` — `FactRepository`, `FactRepositoryImpl` (источник фактов в памяти).
  - `data/manager/` — синглтоны состояния: `FavoritesManager`, `HistoryManager`.
  - `di/` — `AppModule` для провайдера репозитория.
  - `presentation/`
    - `main/` — главный экран (`MainScreen`, `MainViewModel`, UI-компоненты).
    - `favorites/` — экран и VM избранного (`FavoritesScreen`, `FavoritesViewModel`).
    - `history/` — экран и VM истории (`HistoryScreen`, `HistoryViewModel`).
    - `root/` — корневая навигация (`RootNav`) с нижней панелью.
  - `FactsApplication` — инициализация Hilt.
  - `MainActivity` — точка входа, подключает `RootNav`.

Бизнес-логика
- `FactRepository` — контракт получения фактов: случайный по категории и поиск по id.
- `FactRepositoryImpl` — простая in-memory реализация c Map<Category, List<Fact>>.
- `HistoryManager` — хранит `StateFlow<List<Fact>>` последних 20 просмотренных фактов; добавление происходит в `MainViewModel.loadNewFact()`.
- `FavoritesManager` — хранит `StateFlow<Set<Int>>` id избранных фактов и методы add/remove/isFavorite.

Экранная логика
- `MainScreen` (+ `MainViewModel`):
  - Выбор категории через `CategorySelector`.
  - Кнопка «Узнать что-то новое!» вызывает загрузку факта и добавляет его в историю.
  - Карточка `FactCard` показывает факт и кнопку «избранное».
- `HistoryScreen` (+ `HistoryViewModel`):
  - Подписка на историю из `HistoryManager`; список фактов с возможностью отмечать в избранное.
- `FavoritesScreen` (+ `FavoritesViewModel`):
  - По `favoritesManager.favorites` собирает объекты фактов через `FactRepository.getFactById()` и отображает список.

Навигация
Используется `Navigation Compose` и нижняя панель:
- Маршруты: `main`, `favorites`, `history`.
- Реализовано в `presentation/root/RootNav.kt`.

Где смотреть пояснения к коду
Проект комментируется по схеме: в файлах кода встречаются блоки комментариев после определения — строки вида `// 1`, а внизу файла — соответствующие расшифровки пунктов. Например: `MainViewModel.kt`, `FavoritesManager.kt`, `HistoryManager.kt`, `RootNav.kt` и экраны.

Сборка
Зависимости уже добавлены в `build.gradle.kts`:
- `androidx.navigation:navigation-compose`
- Hilt + hilt-navigation-compose
- Compose BOM + Material3

Sync/Build проекта в Android Studio должен проходить без дополнительных шагов.

Возможные улучшения
- Персистентность истории и избранного (DataStore/Room).
- Реактивное обновление экрана избранного через `combine` потоков, чтобы не вызывать `updateFavorites()` вручную.
- Добавить больше категорий и источники сети.

Скринфлоу
- Главная: выбор категории, просмотр факта, добавление в избранное.
- История: список последних фактов.
- Избранное: список отмеченных фактов.


