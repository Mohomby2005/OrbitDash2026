package ir.pouya.orbitdash2026.ui.game;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.SurfaceHolder;
import android.view.SurfaceView;

import ir.pouya.orbitdash2026.data.repo.ScoreRepository;
import ir.pouya.orbitdash2026.game.engine.GameEngine;

public class GameView extends SurfaceView implements SurfaceHolder.Callback, Runnable {

    private final SurfaceHolder holder;
    private Thread loopThread;

    private volatile boolean running = false;
    private volatile boolean paused = false;

    private final GameEngine engine;
    private long lastNs = 0L;

    private boolean gameOverFired = false;

    public GameView(Context context) {
        super(context);

        holder = getHolder();
        holder.addCallback(this);

        setFocusable(true);
        setFocusableInTouchMode(true);

        engine = new GameEngine(context);

        engine.setCallback((finalScore, survivedSeconds) -> {
            if (gameOverFired) return;
            gameOverFired = true;

            new Thread(() -> {
                ScoreRepository repo = new ScoreRepository(getContext());
                repo.insert(finalScore, survivedSeconds);
            }).start();

            Activity a = (Activity) getContext();
            a.runOnUiThread(() -> {
                Intent i = new Intent(getContext(), GameOverActivity.class);
                i.putExtra(GameOverActivity.EXTRA_SCORE, finalScore);
                i.putExtra(GameOverActivity.EXTRA_TIME, survivedSeconds);
                getContext().startActivity(i);
                a.finish();
            });

            stopLoop();
        });
    }

    public synchronized boolean togglePause() {
        paused = !paused;
        lastNs = 0L;
        return paused;
    }

    public void onHostResume() {
        paused = false;
        lastNs = 0L;

        if (holder.getSurface() != null && holder.getSurface().isValid()) {
            if (!running) startLoop();
        }
    }

    public void onHostPause() {
        paused = true;
    }

    public void release() {
        stopLoop();
        engine.release();
    }

    @Override
    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        startLoop();
    }

    @Override
    public void surfaceChanged(SurfaceHolder surfaceHolder, int format, int width, int height) {
        engine.onResize(width, height);
    }

    @Override
    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        stopLoop();
    }

    private void startLoop() {
        if (running) return;
        running = true;
        gameOverFired = false;
        lastNs = 0L;

        loopThread = new Thread(this, "OrbitDash-Loop");
        loopThread.start();
    }

    private void stopLoop() {
        running = false;
        if (loopThread != null) {
            try {
                loopThread.join(400);
            } catch (InterruptedException ignored) {
            }
            loopThread = null;
        }
    }

    @Override
    public void run() {
        final long frameNs = 16_666_667L;

        while (running) {
            if (!holder.getSurface().isValid()) continue;

            long frameStart = System.nanoTime();

            long now = frameStart;
            if (lastNs == 0L) lastNs = now;
            float dt = (now - lastNs) / 1_000_000_000f;
            lastNs = now;

            if (!paused && !gameOverFired) {
                engine.update(dt);
            }

            Canvas c = null;
            try {
                c = holder.lockCanvas();
                if (c != null) {
                    engine.render(c);
                }
            } finally {
                if (c != null) holder.unlockCanvasAndPost(c);
            }

            long frameTime = System.nanoTime() - frameStart;
            long sleepMs = (frameNs - frameTime) / 1_000_000L;
            if (sleepMs > 0) {
                try { Thread.sleep(sleepMs); } catch (InterruptedException ignored) {}
            }
        }
    }

    @Override
    public boolean onTouchEvent(MotionEvent event) {
        if (paused || gameOverFired) return true;

        int a = event.getActionMasked();
        if (a == MotionEvent.ACTION_DOWN) {
            performClick();

            engine.onBoost();
            return true;
        }
        return super.onTouchEvent(event);
    }

    @Override
    public boolean performClick() {
        return super.performClick();
    }
}