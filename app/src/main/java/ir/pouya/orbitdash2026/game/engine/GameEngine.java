package ir.pouya.orbitdash2026.game.engine;

import android.content.Context;

import ir.pouya.orbitdash2026.game.audio.SoundManager;
import ir.pouya.orbitdash2026.game.entities.*;
import ir.pouya.orbitdash2026.game.render.Renderer;
import ir.pouya.orbitdash2026.util.Prefs;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;

public class GameEngine {

    public interface Callback {
        void onGameOver(int finalScore, int survivedSeconds);
    }

    private final Random rnd = new Random();
    private final Renderer renderer = new Renderer();
    private final SoundManager sound;
    private final Prefs prefs;

    private Callback callback;
    private float w, h, cx, cy;
    private float planetR = 180f;
    private float orbitR = planetR + 160f;

    public final Player player;
    private final List<Meteor> meteors = new ArrayList<>();
    private final List<Mine> mines = new ArrayList<>();
    private final List<EnergyOrb> energyOrbs = new ArrayList<>();
    private final List<PowerUp> powerUps = new ArrayList<>();
    private LaserGate laser;
    private float timeSec = 0f;
    private int score = 0;
    private int energy = 0;
    private int combo = 0;

    private float difficulty = 0f;
    private float tMeteor = 0f, tMine = 0f, tEnergy = 0f, tPower = 0f;
    private float magnetSec = 0f;
    private float slowSec = 0f;

    public GameEngine(Context ctx) {
        prefs = new Prefs(ctx);
        sound = new SoundManager(ctx, prefs);

        player = new Player(0, 0, orbitR);
    }

    public void setCallback(Callback cb) { this.callback = cb; }

    public void onResize(int width, int height) {
        w = width; h = height;
        cx = w / 2f; cy = h / 2f;
        laser = new LaserGate(w - 80f, 120f, h - 140f);
    }

    public void onBoost() {
        player.onBoost();
        sound.playBoost();
    }

    public void update(float dt) {
        if (w <= 0 || h <= 0 || laser == null) return;

        timeSec += dt;
        difficulty = Math.min(3.5f, timeSec / 25f);
        if (magnetSec > 0f) magnetSec -= dt;
        if (slowSec > 0f) slowSec -= dt;

        float slowFactor = (slowSec > 0f) ? 0.55f : 1f;

        player.update(dt, cx, cy);
        laser.update(dt * slowFactor, difficulty);
        spawn(dt);

        for (Meteor m : meteors) {
            m.x += m.vx * dt * slowFactor;
            m.y += m.vy * dt * slowFactor;
            if (m.x < -200 || m.x > w + 200 || m.y < -200 || m.y > h + 200) m.alive = false;
        }

        if (magnetSec > 0f) {
            for (EnergyOrb e : energyOrbs) {
                float dx = player.x - e.x;
                float dy = player.y - e.y;
                e.x += dx * dt * 2.8f;
                e.y += dy * dt * 2.8f;
            }
        }

        handleCollisions();
        cleanup();

        score = (int) (timeSec * 20) + energy * 25 + combo * 10;

        // GameOver?
        if (player.lives <= 0 && callback != null) {
            callback.onGameOver(score, (int) timeSec);
        }
    }

    private void spawn(float dt) {
        tMeteor += dt;
        tMine += dt;
        tEnergy += dt;
        tPower += dt;

        float meteorEvery = lerp(1.1f, 0.55f, difficulty / 3.5f);
        float mineEvery = lerp(3.2f, 1.7f, difficulty / 3.5f);
        float energyEvery = 0.9f;
        float powerEvery = 7.5f;

        if (tMeteor >= meteorEvery) {
            tMeteor = 0f;
            spawnMeteor();
        }
        if (tMine >= mineEvery) {
            tMine = 0f;
            spawnMine();
        }
        if (tEnergy >= energyEvery) {
            tEnergy = 0f;
            spawnEnergy();
        }
        if (tPower >= powerEvery) {
            tPower = 0f;
            spawnPowerUp();
        }
    }

    private void spawnMeteor() {
        int side = rnd.nextInt(4);
        float x, y, vx, vy;

        float speed = lerp(240f, 520f, difficulty / 3.5f);

        if (side == 0) { // left
            x = -60; y = rnd.nextFloat() * h;
            vx = speed; vy = (rnd.nextFloat() - 0.5f) * 160f;
        } else if (side == 1) { // right
            x = w + 60; y = rnd.nextFloat() * h;
            vx = -speed; vy = (rnd.nextFloat() - 0.5f) * 160f;
        } else if (side == 2) { // top
            x = rnd.nextFloat() * w; y = -60;
            vx = (rnd.nextFloat() - 0.5f) * 160f; vy = speed;
        } else { // bottom
            x = rnd.nextFloat() * w; y = h + 60;
            vx = (rnd.nextFloat() - 0.5f) * 160f; vy = -speed;
        }

        meteors.add(new Meteor(x, y, 22f + rnd.nextFloat() * 10f, vx, vy));
    }

    private void spawnMine() {
        float a = rnd.nextFloat() * (float) Math.PI * 2f;
        float rr = orbitR + (rnd.nextFloat() - 0.5f) * 110f;
        float x = cx + (float) Math.cos(a) * rr;
        float y = cy + (float) Math.sin(a) * rr;
        mines.add(new Mine(x, y));
    }

    private void spawnEnergy() {
        float a = rnd.nextFloat() * (float) Math.PI * 2f;
        float rr = orbitR + (rnd.nextFloat() - 0.5f) * 140f;
        float x = cx + (float) Math.cos(a) * rr;
        float y = cy + (float) Math.sin(a) * rr;
        energyOrbs.add(new EnergyOrb(x, y));
    }

    private void spawnPowerUp() {
        PowerUpType type;
        int r = rnd.nextInt(3);
        type = (r == 0) ? PowerUpType.SHIELD : (r == 1) ? PowerUpType.MAGNET : PowerUpType.SLOW;

        float a = rnd.nextFloat() * (float) Math.PI * 2f;
        float rr = orbitR + (rnd.nextFloat() - 0.5f) * 140f;
        float x = cx + (float) Math.cos(a) * rr;
        float y = cy + (float) Math.sin(a) * rr;
        powerUps.add(new PowerUp(x, y, type));
    }

    private void handleCollisions() {
        if (laser != null && laser.on) {
            float dx = Math.abs(player.x - laser.x);
            if (dx < player.r + 6f) {
                if (player.y > laser.yTop && player.y < laser.yBottom) hitPlayer();
            }
        }

        for (Meteor m : meteors) {
            if (!m.alive) continue;
            if (Collision.circle(player.x, player.y, player.r, m.x, m.y, m.r)) {
                m.alive = false;
                hitPlayer();
            }
        }

        for (Mine mine : mines) {
            if (!mine.alive) continue;
            if (Collision.circle(player.x, player.y, player.r, mine.x, mine.y, mine.r)) {
                mine.alive = false;
                hitPlayer();
            }
        }

        for (EnergyOrb e : energyOrbs) {
            if (!e.alive) continue;
            if (Collision.circle(player.x, player.y, player.r, e.x, e.y, e.r)) {
                e.alive = false;
                energy += 1;
                combo += 1;
                sound.playCollect();
            }
        }

        for (PowerUp pu : powerUps) {
            if (!pu.alive) continue;
            if (Collision.circle(player.x, player.y, player.r, pu.x, pu.y, pu.r)) {
                pu.alive = false;
                applyPowerUp(pu.type);
                sound.playPower();
            }
        }
    }

    private void applyPowerUp(PowerUpType type) {
        switch (type) {
            case SHIELD:
                player.shield += 1;
                break;
            case MAGNET:
                magnetSec = 6f;
                break;
            case SLOW:
                slowSec = 4f;
                break;
        }
    }

    private void hitPlayer() {
        combo = 0;
        sound.playHit();
        boolean dead = player.takeHit();
        if (dead) {
            sound.playGameOver();
        }
    }

    private void cleanup() {
        Iterator<Meteor> itM = meteors.iterator();
        while (itM.hasNext()) if (!itM.next().alive) itM.remove();

        Iterator<Mine> itN = mines.iterator();
        while (itN.hasNext()) if (!itN.next().alive) itN.remove();

        Iterator<EnergyOrb> itE = energyOrbs.iterator();
        while (itE.hasNext()) if (!itE.next().alive) itE.remove();

        Iterator<PowerUp> itP = powerUps.iterator();
        while (itP.hasNext()) if (!itP.next().alive) itP.remove();
    }

    private float lerp(float a, float b, float t) { return a + (b - a) * t; }

    public void render(android.graphics.Canvas c) {
        if (w <= 0 || h <= 0) return;

        renderer.drawBackground(c, w, h, timeSec);
        renderer.drawPlanet(c, cx, cy, planetR);

        if (laser != null) renderer.drawLaser(c, laser);
        renderer.drawMines(c, mines);
        renderer.drawMeteors(c, meteors);
        renderer.drawEnergy(c, energyOrbs);
        renderer.drawPowerUps(c, powerUps);

        renderer.drawPlayer(c, player);
        renderer.drawHud(c, score, energy, player.lives, player.shield, timeSec);
    }

    public int getScore() { return score; }
    public int getSurvivedSeconds() { return (int) timeSec; }

    public void release() { sound.release(); }
}