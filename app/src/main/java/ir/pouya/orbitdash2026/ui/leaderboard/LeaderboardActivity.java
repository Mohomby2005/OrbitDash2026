package ir.pouya.orbitdash2026.ui.leaderboard;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

import ir.pouya.orbitdash2026.R;
import ir.pouya.orbitdash2026.data.db.ScoreItem;
import ir.pouya.orbitdash2026.data.repo.ScoreRepository;

public class LeaderboardActivity extends AppCompatActivity {

    @Override protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_leaderboard);

        RecyclerView rv = findViewById(R.id.rvScores);
        rv.setLayoutManager(new LinearLayoutManager(this));

        new Thread(() -> {
            List<ScoreItem> items = new ScoreRepository(this).top10();
            runOnUiThread(() -> rv.setAdapter(new ScoreAdapter(items)));
        }).start();
    }
}