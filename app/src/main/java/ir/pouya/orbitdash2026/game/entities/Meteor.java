package ir.pouya.orbitdash2026.game.entities;

public class Meteor extends Entity {
    public float vx, vy;
    public Meteor(float x, float y, float r, float vx, float vy) {
        super(x, y, r);
        this.vx = vx; this.vy = vy;
    }
}