# Голоса Karta Auto на ГУ: что внутри (2026-12-26, только чтение)

Каталог: /sdcard/kartaAutomotive/com.kartatech.kartaauto.roctec.gac60ui/products. Все файлы датированы 2021-01-01 03:00 (положены при сборке прошивки, не скачаны).

| Файл | Размер | Описание в заголовке EPA1.0 |
|---|---|---|
| TARIKARW_VOICE_NUANCE | 41,7 МБ | type=nuance, locale=ar-SA, gender=male, 22050 Гц, внутри rw_tarik_embedded-pro_1-1-5.dat и pipeline arw_tarik_22 |
| LEAHRU_VOICE_LEGACY | 1,1 МБ | type=legacy, locale=ru-RU, gender=female, 16000 Гц, audio_format=ogg (Vorbis) |
| ANAES / CARLAPT / MARYEN / CANTONESECN / MANDARINCN / ZHANGCN _VOICE_LEGACY | ~1 МБ | то же, legacy-пакеты записанных фраз |

Выводы:
- Nuance Vocalizer на ГУ есть только с арабским голосом Tarik (ar-SA). Русского голоса Nuance нет.
- Русский голос Karta (Leah) это legacy: набор записанных фрагментов в Ogg Vorbis (10_kph, left_ahead, right_ahead, roundabout, 1_exit..., reduce_speed и т.п.), не синтезатор. Произвольный текст им не озвучить.
- Следствие: сервис TextToSpeechService поверх Nuance для русского смысла не имеет. Варианты: сборка русской озвучки манёвров из фрагментов Leah (ограниченный словарь) или другой движок.
- Копия LEAHRU на ПК: D:\ClaudeADB_Shell\nuance_work\voices\LEAHRU_VOICE_LEGACY.bin.
