package com.gs8.leahtts;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.TreeSet;

/**
 * Русский текст манёвра -> список имён фраз Leah. Слова, которых нет в словаре, пропускаются.
 * Токен вида «@имя» вставляет фразу напрямую (для проверки), «@pause» даёт паузу.
 */
public final class PhraseComposer {

    public static final String PAUSE = "@pause";

    private final Set<String> names;
    private final TreeSet<Integer> numbers = new TreeSet<>();

    public PhraseComposer(Set<String> clipNames) {
        this.names = clipNames;
        for (String n : clipNames) {
            if (n.matches("\\d+")) numbers.add(Integer.parseInt(n));
        }
    }

    /** Ближайшее число, для которого есть запись. */
    public int nearestNumber(int n) {
        Integer lo = numbers.floor(n), hi = numbers.ceiling(n);
        if (lo == null) return hi == null ? n : hi;
        if (hi == null) return lo;
        return (n - lo) <= (hi - n) ? lo : hi;
    }

    private void add(List<String> out, String name) {
        if (names.contains(name)) out.add(name);
    }

    private static int ordinal(String w) {
        String[] o = {"перв", "втор", "трет", "четв", "пят", "шест", "седьм", "восьм"};
        for (int i = 0; i < o.length; i++) if (w.startsWith(o[i])) return i + 1;
        return 0;
    }

    public List<String> compose(String text) {
        List<String> out = new ArrayList<>();
        String s = text.toLowerCase(Locale.ROOT).replace('ё', 'е');
        // запятая и точка между словами дают паузу
        String[] raw = s.replaceAll("([,.;:!?])(\\s|$)", " , ").split("\\s+");
        boolean slightly = false, sharp = false, keep = false;
        for (int i = 0; i < raw.length; i++) {
            String w = raw[i];
            if (w.isEmpty()) continue;
            if (w.equals(",")) { if (!out.isEmpty() && !PAUSE.equals(out.get(out.size() - 1))) out.add(PAUSE); continue; }
            if (w.startsWith("@")) { out.add(w.substring(1).equals("pause") ? PAUSE : w.substring(1)); continue; }
            if (w.matches("\\d+([.,]\\d+)?")) {
                double v = Double.parseDouble(w.replace(',', '.'));
                String next = i + 1 < raw.length ? raw[i + 1] : "";
                boolean km = next.startsWith("км") || next.startsWith("километр");
                boolean m = next.startsWith("метр") || next.equals("м");
                if (km && v == Math.rint(v) && v >= 1 && v <= 9) {
                    add(out, String.valueOf((int) v)); add(out, "kilometers"); i++;
                } else if (km || m) {
                    int meters = (int) Math.round(km ? v * 1000 : v);
                    add(out, String.valueOf(nearestNumber(meters)));
                    add(out, "meters"); i++;
                } else {
                    add(out, String.valueOf(nearestNumber((int) Math.round(v))));
                }
                continue;
            }
            if (w.startsWith("через")) { add(out, "after"); continue; }
            if (w.startsWith("затем") || w.startsWith("потом")) { add(out, "then"); continue; }
            if (w.equals("и")) { add(out, "and"); continue; }
            if (w.startsWith("снова") || w.startsWith("опять")) { add(out, "again"); continue; }
            if (w.startsWith("плавн") || w.startsWith("слегка") || w.startsWith("немного")) { slightly = true; continue; }
            if (w.startsWith("резк") || w.startsWith("круто")) { sharp = true; continue; }
            if (w.startsWith("держи")) { keep = true; continue; }
            if (w.startsWith("налево") || w.startsWith("влево") || w.startsWith("левее") || w.equals("левый") || w.startsWith("лев")) {
                add(out, keep ? "keep_left" : sharp ? "sharp_left" : slightly ? "turn_slightly_left" : "turn_left");
                slightly = sharp = keep = false; continue;
            }
            if (w.startsWith("направо") || w.startsWith("вправо") || w.startsWith("правее") || w.startsWith("прав")) {
                add(out, keep ? "keep_right" : sharp ? "sharp_right" : slightly ? "turn_slightly_right" : "turn_right");
                slightly = sharp = keep = false; continue;
            }
            if (w.startsWith("разверн") || w.startsWith("разворот")) { add(out, "turn_around"); continue; }
            if (w.startsWith("кольц") || w.startsWith("круг")) { add(out, "enter_roundabout"); continue; }
            if (w.startsWith("прямо")) { add(out, "go_straight_on"); continue; }
            if (w.startsWith("съезд") || w.startsWith("выезд")) {
                String prev = i > 0 ? raw[i - 1] : "";
                String nxt = i + 1 < raw.length ? raw[i + 1] : "";
                int n = prev.matches("\\d") ? Integer.parseInt(prev) : ordinal(prev);
                if (n == 0 && nxt.matches("\\d")) { n = Integer.parseInt(nxt); i++; }
                if (n == 0) n = ordinal(nxt);
                add(out, n >= 1 && n <= 8 ? "take_" + n + "_exit" : "take_next_exit");
                continue;
            }
            if (w.startsWith("прибы") || w.startsWith("прибуд") || w.startsWith("назначен")) { add(out, "reached_destination"); continue; }
            if (w.startsWith("внимание")) { add(out, "attention"); continue; }
            if (w.startsWith("камер")) { add(out, "hidden_camera"); continue; }
            if (w.startsWith("радар")) { add(out, "approach_fixed_radar"); continue; }
            if (w.startsWith("снизьте") || w.startsWith("сбросьте")) { add(out, "reduce_speed"); continue; }
            // остальные слова («поверните», «метров» без числа и т.д.) пропускаем
        }
        while (!out.isEmpty() && PAUSE.equals(out.get(out.size() - 1))) out.remove(out.size() - 1);
        return out;
    }
}
