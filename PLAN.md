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

## Этап 2 — что уже есть / чего не хватает (сравнение с BitChord)

### Статистика (LastWave сейчас)
- `data/local/db/ListeningHistoryEntity.kt` + `AppDatabase` (Room): история прослушиваний, агрегации (track/album summaries, listening time), дедупликация `insertNewListens`.
- `data/repository/HomeRepository.kt` + `ui/home/HomeViewModel.kt`: загрузка статистики (локально из Room или из Last.fm/ListenBrainz), периоды/источник (Local/Last.fm/ListenBrainz), top tracks/artists/albums, scrobbles, таймер сессии.
- `ui/home/HomeScreenStats.kt`, `HomeListeningTime.kt`, `StatsCollapse.kt`: карточки счётчиков, подиум top artists/albums/genres, список треков, время прослушивания.
- Скробблинг/импорт в историю: `ScrobbleRepository` (+ сервисы Last.fm/ListenBrainz).

### Статистика в BitChord (что полезно и чего нет у LastWave)
- `data/stats/ListeningStats.kt`: хранение по месяцам (JSON buckets), выбор периода (week/month/year/all-time), суммарное время, разрез по дням (day buckets) для графика/динамики.
- `ui/screens` (Replay/Stats UI): экран с периодами и наглядной разбивкой по времени/дням.

**Решение (не дублировать):** базовая статистика у LastWave уже есть. Недостающее — экспорт/сохранение истории прослушиваний в бэкапе (BitChord включает listening в backup) и явный период «всё время / 7 дней / 30 дней» уже частично покрыт источниками; добавим в бэкап историю прослушиваний (совместимо, без ломки) + мелкую недостающую агрегацию (общее время за период из локальной истории) только если её реально нет. Не трогаем плеер/эквалайзер/звук.

### Бэкап (LastWave сейчас)
- `data/backup/BackupRepository.kt` + `BackupSecrets.kt`: экспорт/импорт JSON (v9) — все DataStore (настройки + autoeq/loudness/automix/usb), плейлисты, recommendation exclusions; откат при ошибке; исключает сессионные ключи/токены (YouTube cookies/tokens, Spotify tokens) — секреты не попадают.
- UI: `ui/settings/SettingsScreen.kt` / `SettingsViewModel.kt` (Backup & Restore: экспорт/импорт, подтверждение).

### Бэкап в BitChord (что полезно и чего нет у LastWave)
- `data/stats/Backup.kt`: бэкап включает **настройки + историю прослушиваний** (listening buckets) в одном файле; аккуратная типизация значений.
- `data/backup/DriveBackup.kt`: авто-бэкап в Google Drive (опционально, требует Google Play services/аккаунт).

**Решение (не дублировать):** ручной локальный бэкап настроек уже есть. Недостающее — включить в бэкап **локальную историю прослушиваний** (Room `listening_history`) с безопасным восстановлением (merge/replace аккуратно) и версионированием схемы; секреты/токены/cookies по-прежнему исключены. Google Drive авто-бэкап не добавляю (тяжёлая зависимость, не «бэкап настроек» по смыслу задачи и риск сборки).
