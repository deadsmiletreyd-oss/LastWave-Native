# LastWave-Native — карта кода (этап build-test)

## Плеер
- `app/src/main/java/com/lastwave/app/ui/player/FullPlayer.kt` — главный полноэкранный плеер (Compose), раскладки/анимации/управление.
- `app/src/main/java/com/lastwave/app/ui/player/FullPlayerLandscape.kt` — ландшафтная раскладка плеера.
- `app/src/main/java/com/lastwave/app/ui/player/MiniPlayer.kt` — мини‑плеер.
- `app/src/main/java/com/lastwave/app/ui/player/VideoPlayerScreen.kt` — экран видео‑плеера.
- `app/src/main/java/com/lastwave/app/ui/player/AudioControlsSheet.kt` — нижняя панель аудио‑контролей из плеера.
- `app/src/main/java/com/lastwave/app/ui/player/PlayerViewModel.kt` / состояние очереди/управления — рядом в `app/src/main/java/com/lastwave/app/ui/player/`.
- Логика воспроизведения (не UI): `app/src/main/java/com/lastwave/app/playback/MusicPlayer.kt`, `MusicPlayerQueue.kt`, `MusicPlayerSession.kt`, `MusicPlayerAutomix.kt`, `MusicPlayerCast.kt`.

## Эквалайзер
- UI‑экран AutoEQ/настроек эквалайзера: `app/src/main/java/com/lastwave/app/ui/settings/autoeq/AutoEqScreen.kt`, `AutoEqViewModel.kt`.
- Bottom sheet эквалайзера в настройках: `app/src/main/java/com/lastwave/app/ui/settings/SettingsEqualizerSheet.kt`.
- Хранение настроек: `app/src/main/java/com/lastwave/app/data/local/EqualizerPreferences.kt`.
- Данные/пресеты AutoEQ: `app/src/main/java/com/lastwave/app/data/autoeq/` (`AutoEqCatalog.kt`, `AutoEqController.kt`, `PeqModel.kt`).
- Применение DSP/эффектов: `app/src/main/java/com/lastwave/app/playback/AudioEffectsEngine.kt`, нативный DSP в `app/src/main/cpp/` (`ParametricEq.cpp/h`, `DspProcessor.cpp/h`, `SoundGraph.cpp/h`).

## Настройки звука
- Секция звука в настройках: `app/src/main/java/com/lastwave/app/ui/settings/SettingsAudioSection.kt`.
- Общий экран настроек: `app/src/main/java/com/lastwave/app/ui/settings/SettingsScreen.kt`, `SettingsViewModel.kt`.
- Предпочтения (в т.ч. аудио‑опции): `app/src/main/java/com/lastwave/app/data/local/SettingsPreferences.kt`.

## Интерфейс (основные экраны)
- Домашний экран: `app/src/main/java/com/lastwave/app/ui/home/HomeScreen.kt` (+ `HomeScreenHeader.kt`, `HomeScreenShelves.kt`, `HomeViewModel.kt`).
- Поиск/библиотека/лента: `app/src/main/java/com/lastwave/app/ui/search/`, `app/src/main/java/com/lastwave/app/ui/library/`, `app/src/main/java/com/lastwave/app/ui/feed/`.
- Экран настроек и подразделы: `app/src/main/java/com/lastwave/app/ui/settings/` (Appearance, Accounts, Downloads, Storage, Import и др.).
- Навигация: `app/src/main/java/com/lastwave/app/ui/navigation/` (если используется) и корневой `MainActivity` в `app/src/main/java/com/lastwave/app/`.

## Статистика
- UI статистики на главном экране: `app/src/main/java/com/lastwave/app/ui/home/HomeScreenStats.kt`, `HomeListeningTime.kt`, `StatsCollapse.kt`.
- Данные/модели прослушиваний: `app/src/main/java/com/lastwave/app/data/local/` и `app/src/main/java/com/lastwave/app/data/stats/` (история/агрегация), используются `HomeViewModel.kt`.
- Скробблинг (внешняя статистика): `app/src/main/java/com/lastwave/app/data/scrobbler/`, настройки в `app/src/main/java/com/lastwave/app/ui/settings/SettingsScrobblersSection.kt`.

## Сборка (этот этап)
- Workflow debug APK: `.github/workflows/build-debug-apk.yml` (push в `build-test` + ручной запуск, артефакт `app/build/outputs/apk/debug/*.apk`).
- Существующий CI: `.github/workflows/build.yml` (release/test, без триггера на `build-test`).
