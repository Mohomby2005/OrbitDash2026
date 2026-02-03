package ir.pouya.orbitdash2026.game.entities;

public abstract class Entity {
    public float x, y, r;
    public boolean alive = true;

    protected Entity(float x, float y, float r) {
        this.x = x; this.y = y; this.r = r;
    }
}