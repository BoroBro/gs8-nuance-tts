# LEAHRU_VOICE_LEGACY: список фраз (ru-RU, Leah, Ogg Vorbis 16 кГц)

Контейнер EPA1.0: после свойств идёт префиксное дерево имён (узлы с метками и 32-битными указателями на потомков), смещения данных считаются от 3260. Всего 108 фраз, каждая один Ogg-поток (4–24 КБ, примерно 0,3–1,5 с).
Разбор: nuance_work/voices/leah_epa_parse.py и leah_phrases.csv на ПК (D:\ClaudeADB_Shell). Фразы по слуху не проверялись, смысл взят из имён.

Числа: 1 2 3 4 5 6 7 8 9; 10 50 80; 100 150 200 250 300 350 400 500 600 700 800 900 1000.
Скорости: 100_kph 110_kph 120_kph 130_kph 30_kph 40_kph 50_kph 60_kph 70_kph 80_kph 90_kph; 20_mph 30_mph 40_mph 50_mph 60_mph 70_mph.
Единицы: meters kilometers miles yards.
Связки: after again and and_immediately then until_next_exit until_second_exit until_thrid_exit.
Манёвры: turn_left turn_right turn_slightly_left turn_slightly_right sharp_left sharp_right keep_left keep_right uturn_ahead turn_around turn_first_left turn_first_right turn_second_left turn_second_right turn_third_left turn_third_right go_straight_on enter_roundabout.
Съезды и дороги: take_1_exit..take_8_exit take_next_exit exit_ahead exit_at exit_left_ahead exit_right_ahead take_highway leave_highway take_ferry toll_charge reached_destination.
Предупреждения: speed_legal_limit_warning please_reduce_less_than reduce_speed attention approach_fixed_radar approaching_controlled_speed_zone entering_controlled_speed_zone hidden_camera hidden_radar_zone checkpoint_beep wdw_warning_beep exit_warning_beep custom_poi_alert_sound custom_poi_rr_crossing custom_poi_shutter custom_poi_turkey_call gps_on gps_off.

## Как звучат (прослушано на ГУ 2026-12-26, канал GIS)
- Числа 1–1000, meters, kilometers, after, then: нормально.
- attention («Внимание») и reduce_speed («Снизьте скорость»): звучат.
- turn_left: «Поверните налево» целой фразой.
- turn_slightly_left/right: «Сдайте влево / вправо» (не «плавно»).
- sharp_left/right: «Крутой поворот».
- uturn_ahead («Впереди разворот») и turn_around («Развернитесь») звучат по-разному.
- speed_legal_limit_warning (0,12 с): не слышен.
- Съезды (со слов Alex, прослушано): take_8_exit «Выезжайте на 8-м съезде», take_next_exit «Выезжайте на ближайшем съезде», exit_ahead «Впереди выезд», exit_left_ahead «Впереди съезжайте налево», exit_right_ahead «Впереди съезжайте направо», exit_at «Съезд», until_next_exit «До ближайшего съезда», until_second_exit «До второго съезда», until_thrid_exit «До третьего съезда», take_highway «Въезжайте на автостраду».
