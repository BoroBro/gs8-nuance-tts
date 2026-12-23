# Nuance Vocalizer из Karta Auto: этап 1 (разбор по APK, 2026-12-23)

Источник: D:\ClaudeADB_Shell\fw_apks\automotive_roctec.apk (classes2.dex, jadx 1.5.1). На ГУ ничего не менялось.

## Что есть
- SDK Nuance целиком в dex: com.nuance.android.vocalizer.{VocalizerEngine, VocalizerVoice, VocalizerEngineListener,...}.
  Нативная часть: libNuanceVocalizer.so (arm64 на ГУ: /system/priv-app/automotive_roctec/lib/arm64/).
- Публичное API простое: new VocalizerEngine(Context); setListener(VocalizerEngineListener);
  initialize() (асинхронно, состояние 2 = INITIALIZED); getVoiceList(); loadVoice(voice);
  setSpeechVolume/Rate/Pitch, setSpeechTextFormat(0 обычный/1 SSML); speak(text,false,id); stop(); release().
  setAudioStream(int), setAudioOutputListener(...) для своего вывода PCM (подходит для TextToSpeechService).
- Данные голоса отдаёт интерфейс com.nuance.android.vocalizer.externalassets.ExternalAssetManager { list(dir), open(path), openFd(path) },
  регистрируется ДО создания движка: ExternalAssetManagerFactory.externalAssetManager = <реализация>.
  SDK ждёт в каталоге "vocalizer" файлы *.xmf (данные) и *.jet (pipeline-заголовки).
- Реализация у Karta: com.ndrive.common.services.ah.c$a. Имена из контейнера: суффикс .hdr -> .jet, .dat -> .xmf.
  Файлы берутся по (offset,length) внутри ОДНОГО файла голоса (AssetFileDescriptor со смещением).
- Контейнер голоса: формат nDrive "EPA1.0" (так же textures.epa в APK): магическая строка EPA1.0, хэш, таблица свойств (major/minor/product_type...), затем таблица файлов (имя, offset, length).
  Разбирает нативно com.ndrive.libmi9.commoncode.Epa.getEpaFiles (libmi9.so). Формат по заголовку простой, можно повторить на Java или звать Epa из Karta.
- Лицензия: у самого VocalizerEngine параметров лицензии нет. Лицензионная часть Karta (GuaranteeLicenseJob, LicenseChecker) относится к продукту/файлу голоса,
  не к движку. Проверится только пробой.

## Файлы на ГУ (Karta)
/sdcard/kartaAutomotive/com.kartatech.kartaauto.roctec.gac60ui/products/TARIKARW_VOICE_NUANCE.1930708494 (40 МБ, русский голос Nuance)
и LEAHRU_VOICE_LEGACY.2031184034 (1 МБ, legacy).

## План
1. Парсер EPA1.0 (на ПК по образцу из файла голоса, только чтение).
2. Консольный/тестовый APK: DexClassLoader из APK Karta + System.load libNuanceVocalizer.so, ExternalAssetManager по EPA, speak на ГУ (по «да»).
3. TextToSpeechService-обёртка (PCM через setAudioOutputListener).
4. Интеграция с NavTBox, тесты.
Риски: нативный JNI привязан к имени класса и загрузчику; возможная проверка лицензии в библиотеке; EPA может быть зашифрован частично.
