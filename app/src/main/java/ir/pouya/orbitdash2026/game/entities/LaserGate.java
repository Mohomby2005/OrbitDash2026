package ir.pouya.orbitdash2026.game.entities;

public class LaserGate {
    public float x;
    public float yTop, yBottom;
    public boolean on = false;

    private float timer = 0f;
    public float period = 2.6f;

    public LaserGate(float x, float yTop, float yBottom) {
        this.x = x;
        this.yTop = yTop;
        this.yBottom = yBottom;
    }

    public void update(float dt, float difficulty) {
        timer += dt * (1f + 0.25f*difficulty);
        if (timer >= period) {
            timer = 0f;
            on = !on;
        }
    }
}