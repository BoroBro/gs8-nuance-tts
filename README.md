# gs8-nuance-tts

Android-сервис `TextToSpeechService` поверх Nuance Vocalizer из штатной Karta Auto на ГУ GAC GS8.

Принципы:
- Никаких чужих файлов в репозитории и сборке: библиотека (`libNuanceVocalizer.so`, классы SDK) и голос берутся у установленной на ГУ Karta Auto.
- Лёгкая нагрузка на ГУ (Android 9, ресурсы на пределе).
- Цель: использовать как обычный системный TTS (NavTBox и др.).

Статус: этап 1 (разбор SDK по APK) завершён, см. [docs/stage1-findings.md](docs/stage1-findings.md). Дальше: парсер контейнера EPA1.0, тестовый APK.
