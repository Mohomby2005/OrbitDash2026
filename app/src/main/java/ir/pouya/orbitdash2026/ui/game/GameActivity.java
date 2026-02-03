package ir.pouya.orbitdash2026.ui.game;

import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

import ir.pouya.orbitdash2026.R;

public class GameActivity extends AppCompatActivity {

    private GameView gameView;
    private View overlayPause;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_game);

        FrameLayout container = findViewById(R.id.gameContainer);
        overlayPause = findViewById(R.id.overlayPause);
        FloatingActionButton fabPause = findViewById(R.id.fabPause);

        gameView = new GameView(this);
        container.addView(gameView);

        fabPause.setOnClickListener(v -> togglePause());
        overlayPause.setOnClickListener(v -> togglePause());
    }

    private void togglePause() {
        if (gameView == null) return;
        boolean pausedNow = gameView.togglePause();
        overlayPause.setVisibility(pausedNow ? View.VISIBLE : View.GONE);
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (gameView != null) gameView.onHostResume();
        if (overlayPause != null) overlayPause.setVisibility(View.GONE);
    }

    @Override
    protected void onPause() {
        if (gameView != null) gameView.onHostPause();
        super.onPause();
    }

    @Override
    protected void onDestroy() {
        if (gameView != null) gameView.release();
        super.onDestroy();
    }
}