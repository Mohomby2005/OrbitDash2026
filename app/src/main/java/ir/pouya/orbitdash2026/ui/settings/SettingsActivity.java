package ir.pouya.orbitdash2026.ui.settings;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.switchmaterial.SwitchMaterial;
import ir.pouya.orbitdash2026.R;
import ir.pouya.orbitdash2026.util.Prefs;

public class SettingsActivity extends AppCompatActivity {

    @Override protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_settings);

        Prefs prefs = new Prefs(this);

        SwitchMaterial swSound = findViewById(R.id.swSound);
        SwitchMaterial swVibrate = findViewById(R.id.swVibrate);

        swSound.setChecked(prefs.soundOn());
        swVibrate.setChecked(prefs.vibrateOn());

        swSound.setOnCheckedChangeListener((b, v) -> prefs.setSoundOn(v));
        swVibrate.setOnCheckedChangeListener((b, v) -> prefs.setVibrateOn(v));
    }
}