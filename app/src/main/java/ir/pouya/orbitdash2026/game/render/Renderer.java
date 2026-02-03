package ir.pouya.orbitdash2026.game.render;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.graphics.Typeface;

import ir.pouya.orbitdash2026.game.entities.*;

import java.util.List;

public class Renderer {

    private final Paint p = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Paint hud = new Paint(Paint.ANTI_ALIAS_FLAG);

    public Renderer() {
        hud.setTextSize(44f);
        hud.setTypeface(Typeface.DEFAULT_BOLD);
    }
    private void glowCircle(Canvas c, float x, float y, float r, int color, float glow) {
        p.setStyle(Paint.Style.FILL);
        p.setColor(color);
        p.setAlpha(70);
        c.drawCircle(x, y, r + glow, p);

        p.setAlpha(35);
        c.drawCircle(x, y, r + glow * 1.7f, p);

        p.setAlpha(255);
        c.drawCircle(x, y, r, p);
    }
    public void drawBackground(Canvas c, float w, float h, float t) {
        c.drawColor(0xFF050814);
        p.setColor(0x22FFFFFF);
        for (int i=0;i<120;i++){
            float x = (float)((i*97) % (int)w);
            float y = (float)(((i*173) + t*35) % (int)h);
            c.drawCircle(x, y, (i%3)+1, p);
        }
    }

    public void drawPlanet(Canvas c, float cx, float cy, float planetR) {
        RadialGradient g = new RadialGradient(cx, cy, planetR,
                new int[]{0xFF18FFFF, 0xFF0B1021},
                new float[]{0f, 1f}, Shader.TileMode.CLAMP);
        p.setShader(g);
        c.drawCircle(cx, cy, planetR, p);
        p.setShader(null);
        p.setStyle(Paint.Style.STROKE);
        p.setStrokeWidth(6f);
        p.setColor(0x3318FFFF);
        c.drawCircle(cx, cy, planetR + 160f, p);
        p.setStyle(Paint.Style.FILL);
    }

    public void drawPlayer(Canvas c, Player pl) {
        p.setColor(0xFFB3E5FC);
        c.save();
        c.translate(pl.x, pl.y);
        c.rotate((float)Math.toDegrees(pl.angle) + 90f);
        p.setColor(0xFF18FFFF);
        p.setAlpha(60);
        c.drawCircle(0, 0, 32f, p);
        p.setAlpha(30);
        c.drawCircle(0, 0, 46f, p);
        p.setAlpha(255);
        float size = 22f;
        android.graphics.Path path = new android.graphics.Path();
        path.moveTo(0, -size);
        path.lineTo(-size*0.7f, size);
        path.lineTo(size*0.7f, size);
        path.close();
        c.drawPath(path, p);
        p.setColor(0xFF18FFFF);
        c.drawCircle(0, size+10f, 6f, p);

        c.restore();
    }

    public void drawMeteors(Canvas c, List<Meteor> meteors) {
        int col = 0xFFFF7043;
        for (Meteor m: meteors) glowCircle(c, m.x, m.y, m.r, col, 10f);
    }

    public void drawMines(Canvas c, List<Mine> mines) {
        int col = 0xFFFF5252;
        for (Mine m: mines) glowCircle(c, m.x, m.y, m.r, col, 16f);
    }

    public void drawEnergy(Canvas c, List<EnergyOrb> orbs) {
        int col = 0xFFFFD740;
        for (EnergyOrb e: orbs) glowCircle(c, e.x, e.y, e.r, col, 10f);
    }

    public void drawPowerUps(Canvas c, List<PowerUp> pows) {
        for (PowerUp pu: pows) {
            int col;
            switch (pu.type) {
                case SHIELD: col = 0xFF69F0AE; break;
                case MAGNET: col = 0xFF40C4FF; break;
                default: col = 0xFFE040FB; break; // SLOW
            }
            glowCircle(c, pu.x, pu.y, pu.r, col, 14f);
        }
    }

    public void drawLaser(Canvas c, LaserGate gate) {
        if (!gate.on) return;
        p.setStyle(Paint.Style.STROKE);
        p.setStrokeCap(Paint.Cap.ROUND);
        p.setColor(0xFFFF1744);
        p.setAlpha(70);
        p.setStrokeWidth(26f);
        c.drawLine(gate.x, gate.yTop, gate.x, gate.yBottom, p);
        p.setAlpha(255);
        p.setStrokeWidth(10f);
        c.drawLine(gate.x, gate.yTop, gate.x, gate.yBottom, p);
        p.setStyle(Paint.Style.FILL);
    }

    public void drawHud(Canvas c, int score, int energy, int lives, int shield, float seconds) {
        hud.setColor(0xFFEAF2FF);
        c.drawText(String.format("%05d", score), 40f, 80f, hud);

        hud.setTextSize(32f);
        c.drawText("TIME " + (int)seconds + "s", 40f, 130f, hud);
        c.drawText("ENERGY " + energy, 40f, 175f, hud);

        c.drawText("LIVES " + lives, c.getWidth() - 260f, 80f, hud);
        c.drawText("SHIELD " + shield, c.getWidth() - 260f, 130f, hud);

        hud.setTextSize(44f);
    }
}