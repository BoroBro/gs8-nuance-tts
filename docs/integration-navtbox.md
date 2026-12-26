# Встраивание Leah TTS в NavTBox

Цель: один APK вместо двух. Основная копия живёт в этом репозитории (app/src/main/java/com/gs8/leahtts), в NavTBox переносится копия; правки сначала сюда, потом копированием.

## Что переносить
Классы (пакет сменить на `com.gs8.navtbox.leahtts`, содержимое не менять): `EpaReader`, `PhraseComposer`, `ClipDecoder`, `ClipStore`, `LeahTtsService`, `CheckVoiceData`, `GetSampleText`.
`MainActivity` НЕ переносить (в NavTBox свой экран); для проверки достаточно пункта в настройках NavTBox «Проверить Leah» с вызовом `ClipStore.get().ensureLoaded()` и тестовой фразой.
Ресурс: `res/xml/tts_engine.xml` (settingsActivity указать на главную Activity NavTBox).
Тесты: `PhraseComposerTest`, `CoverageTest` (+ `src/test/resources/leah_names.txt`), `EpaReaderTest` (по `LEAH_FILE`).

## Манифест NavTBox
```xml
<uses-permission android:name="android.permission.READ_EXTERNAL_STORAGE" />
<uses-permission android:name="android.permission.WRITE_EXTERNAL_STORAGE" />  <!-- группа sdcard_rw: файл Karta rw-rw---- -->
<service android:name=".leahtts.LeahTtsService" android:exported="true" android:label="Leah (Karta Auto)">
    <intent-filter><action android:name="android.intent.action.TTS_SERVICE" /><category android:name="android.intent.category.DEFAULT" /></intent-filter>
    <meta-data android:name="android.speech.tts" android:resource="@xml/tts_engine" />
</service>
<activity android:name=".leahtts.CheckVoiceData" android:exported="true" android:theme="@android:style/Theme.NoDisplay">
    <intent-filter><action android:name="android.speech.tts.engine.CHECK_TTS_DATA" /><category android:name="android.intent.category.DEFAULT" /></intent-filter>
</activity>
<activity android:name=".leahtts.GetSampleText" android:exported="true" android:theme="@android:style/Theme.NoDisplay">
    <intent-filter><action android:name="android.speech.tts.engine.GET_SAMPLE_TEXT" /><category android:name="android.intent.category.DEFAULT" /></intent-filter>
</activity>
```
Замечания:
- В NavTBox targetSdk 34, на ГУ Android 9: разрешения хранилища выдаются `pm grant` (после установки), runtime-запрос надо добавить в экран настроек. Файл Karta читается без scoped storage (на Android 9 его нет). На боксе (Android 15) файла Karta нет: сервис вернёт `error()`, озвучка на боксе остаётся за RHVoice/другим движком.
- Перед установкой NavTBox с движком удалить отдельное приложение `com.gs8.leahtts` (иначе два движка).
- Движок выбирает NavTBox через `TextToSpeech(ctx, listener, "com.gs8.navtbox")`; канал GIS задаётся `setAudioAttributes` (usage 17, content type 5), сервис сам звук не играет.
- Не вызывать `ClipStore.ensureLoaded()` на главном потоке при старте: чтение файла 1,1 МБ занимает доли секунды, но декодирование фраз лучше делать в потоке синтеза (так и сделано).

## Что говорит композитор
Правила и словарь: README.md и docs/leah-phrases.md. Для лимитов: «превышение лимита 60» -> [speed_legal_limit_warning (щелчок 0,12 с), 60_kph]; скорость без единицы после слов «лимит/ограничение/скорость/превышение» читается как км/ч. Доступны км/ч: 30–130 шагом 10 (кроме 10, 20, 140+).
