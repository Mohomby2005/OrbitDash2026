package ir.pouya.orbitdash2026.ui.menu;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;

import ir.pouya.orbitdash2026.R;
import ir.pouya.orbitdash2026.ui.game.GameActivity;
import ir.pouya.orbitdash2026.ui.leaderboard.LeaderboardActivity;
import ir.pouya.orbitdash2026.ui.settings.SettingsActivity;
import com.google.android.material.button.MaterialButton;

public class MenuActivity extends AppCompatActivity {
    @Override protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_menu);

        MaterialButton btnPlay = findViewById(R.id.btnPlay);
        MaterialButton btnLeaderboard = findViewById(R.id.btnLeaderboard);
        MaterialButton btnSettings = findViewById(R.id.btnSettings);

        btnPlay.setOnClickListener(v -> startActivity(new Intent(this, GameActivity.class)));
        btnLeaderboard.setOnClickListener(v -> startActivity(new Intent(this, LeaderboardActivity.class)));
        btnSettings.setOnClickListener(v -> startActivity(new Intent(this, SettingsActivity.class)));
    }
}