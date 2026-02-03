package ir.pouya.orbitdash2026.util;

import android.content.Context;
import android.content.SharedPreferences;

public class Prefs {
    private final SharedPreferences sp;

    public Prefs(Context ctx) {
        sp = ctx.getSharedPreferences("orbitdash_prefs", Context.MODE_PRIVATE);
    }

    public boolean soundOn() { return sp.getBoolean("soundOn", true); }
    public void setSoundOn(boolean v) { sp.edit().putBoolean("soundOn", v).apply(); }

    public boolean vibrateOn() { return sp.getBoolean("vibrateOn", true); }
    public void setVibrateOn(boolean v) { sp.edit().putBoolean("vibrateOn", v).apply(); }
}