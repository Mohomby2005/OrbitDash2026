package ir.pouya.orbitdash2026.game.audio;

import android.content.Context;
import android.media.AudioAttributes;
import android.media.SoundPool;
import android.os.Build;

import ir.pouya.orbitdash2026.util.Prefs;

public class SoundManager {

    private final Prefs prefs;
    private SoundPool pool;

    private int sBoost = 0, sHit = 0, sCollect = 0, sPower = 0, sOver = 0;

    public SoundManager(Context ctx, Prefs prefs) {
        this.prefs = prefs;
        pool = buildPool();
    }

    private SoundPool buildPool() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
            AudioAttributes at = new AudioAttributes.Builder()
                    .setUsage(AudioAttributes.USAGE_GAME)
                    .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION)
                    .build();
            return new SoundPool.Builder().setMaxStreams(6).setAudioAttributes(at).build();
        } else {
            return new SoundPool(6, android.media.AudioManager.STREAM_MUSIC, 0);
        }
    }

    private void play(int id) {
        if (!prefs.soundOn()) return;
        if (pool == null) return;
        if (id == 0) return;
        pool.play(id, 1f, 1f, 1, 0, 1f);
    }

    public void playBoost() { play(sBoost); }
    public void playHit() { play(sHit); }
    public void playCollect() { play(sCollect); }
    public void playPower() { play(sPower); }
    public void playGameOver() { play(sOver); }

    public void release() {
        if (pool != null) { pool.release(); pool = null; }
    }
}