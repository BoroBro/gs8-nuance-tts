# Что произносят фразы Leah (распознавание записи Alex, прогон 2026-12-26, канал GIS)

Прогнаны все 108 фраз по одной (порядок: test-order.md), запись распознана автоматически; ниже результат (распознавание, возможны мелкие неточности).

## Числа и единицы
1..9, 10, 50, 80, 100, 150, 200, 250, 300, 350, 400, 500, 600, 700, 800, 900, 1000: произносятся числом («Один», «2», ... «1000»).
`100_kph`...`130_kph`, `30_kph`...`90_kph`: «N километров в час».
`20_mph`...`70_mph`: ПО-АНГЛИЙСКИ «N miles per hour» (в русской озвучке не используются).
meters «Метров», kilometers «Километров», miles «Мили», yards «Ярды», after «Через», again «Ещё раз», and «И», and_immediately «Сразу вслед за этим», then «Затем».

## Манёвры и дороги
turn_left «Поверните налево», turn_right «Поверните направо», turn_slightly_left «Сдайте влево», turn_slightly_right «Сдайте вправо».
sharp_left «Крутой поворот налево», sharp_right «Крутой поворот направо».
turn_first_left/right: «(На первом) повороте поверните налево/направо», turn_second_left/right: «На втором повороте поверните налево/направо», turn_third_left/right: «На третьем повороте поверните налево/направо» (first_left в записи не распознан, first_right распознан как «В повороте поверните направо»).
keep_left «Держитесь левой стороны», keep_right «Держитесь правой стороны».
turn_around «Развернитесь, как только представится возможность», uturn_ahead «Развернитесь впереди».
go_straight_on «Двигайтесь прямо», enter_roundabout «Въезжайте на кольцевую развязку и двигайтесь по кругу».
take_1_exit...take_8_exit «Выезжайте на первом ... восьмом съезде», take_next_exit «Выезжайте на ближайшем съезде».
exit_ahead «Впереди выезд», exit_at «Съезд», exit_left_ahead «Впереди съезжайте налево», exit_right_ahead «Впереди съезжайте направо».
until_next_exit «До ближайшего съезда», until_second_exit «До второго съезда», until_thrid_exit «До третьего съезда».
take_highway «Въезжайте на автостраду», leave_highway «Съезжайте с автострады», take_ferry «Следующий отрезок пути проделайте на пароме», toll_charge «Платный участок дороги», reached_destination «Вы прибыли в пункт назначения».

## Предупреждения
approach_fixed_radar «(Затем) вы приближаетесь к фиксированному радару», attention «Внимание!», reduce_speed «Снизьте скорость», please_reduce_less_than «Пожалуйста, снизьте скорость до», hidden_radar_zone «В зоне работает скрытый радар».
hidden_camera: ПО-АНГЛИЙСКИ «Hidden safety camera zone»; entering_controlled_speed_zone: ПО-ИСПАНСКИ «Entró usted en un tramo de control de velocidad» (не используются).
approaching_controlled_speed_zone (0,9 с): не распознан, вероятно сигнал; не используется для речи.
Звуки без речи: speed_legal_limit_warning (щелчок 0,12 с, не слышен), checkpoint_beep, exit_warning_beep, wdw_warning_beep, gps_on, gps_off, custom_poi_* (по имени).

Вывод: словарь русский, кроме mph, hidden_camera и entering_controlled_speed_zone (чужие языки).

## Уточнения ручного прослушивания (2026-12-26)
- turn_first_left «На первом повороте поверните налево», turn_first_right «На первом повороте поверните направо».
- approaching_controlled_speed_zone: сигнал «дзынь-дзынь-дзынь» (не речь).
- Со слов Alex при быстром прогоне (номера в пакете могли сдвинуться, нужна перепроверка): №10 «звонок переезда» (custom_poi_alert_sound или custom_poi_rr_crossing), №12 «затвор камеры» (custom_poi_shutter).
- Нумерация ручного пакета совпала (№12 затвор, №13 «петух кричит»): custom_poi_shutter «затвор камеры», custom_poi_turkey_call «кричит петух». №10 custom_poi_alert_sound со слов Alex «звонок переезда» (custom_poi_rr_crossing, №11, ещё не описан).
- Повторное прослушивание бипов (Alex): speed_legal_limit_warning (щелчок) и checkpoint_beep: звука нет (слишком коротки, 0,12 и 0,21 с); exit_warning_beep, wdw_warning_beep, gps_on, gps_off: разные странные «трыньканья» (gps_off обратный к gps_on); custom_poi_rr_crossing: звонок переезда. custom_poi_alert_sound: описание Alex не уверен, перепроверить.
- Для озвучки лимита надёжно можно использовать только речь: «Внимание!», «Снизьте скорость», «N километров в час»; щелчок и checkpoint не слышны.
- custom_poi_alert_sound (№10): «донннн» (протяжный гонг/звонок), перепроверено Alex.
