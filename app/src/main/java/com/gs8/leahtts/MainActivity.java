package com.gs8.leahtts;

import android.Manifest;
import android.app.Activity;
import android.content.pm.PackageManager;
import android.media.AudioAttributes;
import android.os.Bundle;
import android.speech.tts.TextToSpeech;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;

import java.util.Locale;

/** Проверка: состояние файла Leah, список фраз и тестовая озвучка через собственный движок. */
public class MainActivity extends Activity {
    private TextView status;
    private EditText input;
    private TextToSpeech tts;
    private boolean ttsReady;

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        if (checkSelfPermission(Manifest.permission.READ_EXTERNAL_STORAGE) != PackageManager.PERMISSION_GRANTED)
            requestPermissions(new String[]{Manifest.permission.READ_EXTERNAL_STORAGE,
                    Manifest.permission.WRITE_EXTERNAL_STORAGE}, 1);
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        int pad = 24; root.setPadding(pad, pad, pad, pad);
        status = new TextView(this);
        input = new EditText(this);
        input.setText("Через 300 метров, плавно направо");
        Button speak = new Button(this); speak.setText("Озвучить");
        Button speakGis = new Button(this); speakGis.setText("Озвучить через канал навигации (GIS)");
        Button list = new Button(this); list.setText("Показать список фраз");
        root.addView(status); root.addView(input); root.addView(speak); root.addView(speakGis); root.addView(list);
        setContentView(root);

        tts = new TextToSpeech(this, st -> {
            ttsReady = st == TextToSpeech.SUCCESS;
            if (ttsReady) tts.setLanguage(new Locale("ru", "RU"));
            refresh();
            // автозапуск из adb: am start ... --es text "..." [--ez gis true]
            String t = getIntent().getStringExtra("text");
            if (ttsReady && t != null) {
                input.setText(t);
                tts.setAudioAttributes(getIntent().getBooleanExtra("gis", true) ? gisAttributes()
                        : new AudioAttributes.Builder().setUsage(AudioAttributes.USAGE_MEDIA)
                        .setContentType(AudioAttributes.CONTENT_TYPE_SPEECH).build());
                tts.speak(t, TextToSpeech.QUEUE_FLUSH, null, "auto");
            }
        }, getPackageName());

        speak.setOnClickListener((View v) -> {
            if (!ttsReady) return;
            tts.setAudioAttributes(new AudioAttributes.Builder().setUsage(AudioAttributes.USAGE_MEDIA)
                    .setContentType(AudioAttributes.CONTENT_TYPE_SPEECH).build());
            tts.speak(input.getText().toString(), TextToSpeech.QUEUE_FLUSH, null, "t1");
        });
        speakGis.setOnClickListener((View v) -> {
            if (!ttsReady) return;
            tts.setAudioAttributes(gisAttributes());
            tts.speak(input.getText().toString(), TextToSpeech.QUEUE_FLUSH, null, "t2");
        });
        list.setOnClickListener((View v) -> {
            String e = ClipStore.get().ensureLoaded();
            status.setText(e != null ? e : "Фраз: " + ClipStore.get().clipCount() + "\n"
                    + ClipStore.get().names());
        });
        refresh();
    }

    /** Канал навигации ГУ, как у NavTBox: usage 17, content type 5 (на ГУ ползунок «навигация»). */
    private static AudioAttributes gisAttributes() {
        AudioAttributes a = new AudioAttributes.Builder().setUsage(17)
                .setContentType(AudioAttributes.CONTENT_TYPE_SPEECH).build();
        try {
            java.lang.reflect.Field f = AudioAttributes.class.getDeclaredField("mUsage");
            f.setAccessible(true); f.setInt(a, 17);
            f = AudioAttributes.class.getDeclaredField("mContentType");
            f.setAccessible(true); f.setInt(a, 5);
        } catch (Throwable ignore) {}
        return a;
    }

    private void refresh() {
        String e = ClipStore.get().ensureLoaded();
        status.setText(e != null ? "Ошибка: " + e
                : "Файл: " + ClipStore.get().loadedFrom() + "\nФраз: " + ClipStore.get().clipCount()
                + "\nДвижок: " + (ttsReady ? "готов" : "не готов"));
    }

    @Override
    public void onRequestPermissionsResult(int c, String[] p, int[] r) { refresh(); }

    @Override
    protected void onDestroy() { if (tts != null) tts.shutdown(); super.onDestroy(); }
}
