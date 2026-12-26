# gs8-nuance-tts (Leah TTS)

Системный движок `TextToSpeechService` для ГУ GAC GS8: озвучивает русский текст манёвров, склеивая записанные фразы голоса Leah из установленной штатной Karta Auto.

Почему так: Nuance Vocalizer в Karta на ГУ только арабский (Tarik), русский голос Leah это набор из 108 записанных фраз, а не синтезатор. Подробности: [docs/stage1b-voices.md](docs/stage1b-voices.md), список фраз: [docs/leah-phrases.md](docs/leah-phrases.md).

Принципы:
- В репозиторий и APK ничего чужого не входит. Файл `LEAHRU_VOICE_LEGACY.*` читается с `/sdcard/kartaAutomotive/.../products` при запуске.
- Лёгкая нагрузка: файл 1,1 МБ читается один раз, фразы декодирует штатный кодек Android и кэширует (около 3 МБ), синтеза нет.
- Дистанции берутся из доступного набора (1–9, 10, 50, 80, 100–900, 1000) и округляются до ближайшего.

Состав: `EpaReader` (контейнер EPA1.0), `PhraseComposer` (русский текст в имена фраз), `ClipDecoder` (Ogg Vorbis в PCM), `LeahTtsService` (движок), `MainActivity` (проверка).
Тесты: `PhraseComposerTest`; `EpaReaderTest` запускается, если задан `LEAH_FILE` с путём к файлу голоса.
Сборка: `gradle :app:assembleDebug` (Android SDK 34).
