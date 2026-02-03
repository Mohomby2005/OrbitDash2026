package ir.pouya.orbitdash2026.game.entities;

public class Player extends Entity {

    public float angle = 0f;
    public float angVel = 1.2f;
    public float orbitRadius;

    private float boostTimer = 0f;

    public int lives = 3;
    public int shield = 0;

    public Player(float cx, float cy, float orbitRadius) {
        super(cx, cy, 18f);
        this.orbitRadius = orbitRadius;
    }

    public void onBoost() { boostTimer = 0.18f; }

    public void update(float dt, float cx, float cy) {
        float boost = (boostTimer > 0f) ? 2.2f : 1f;
        angle += angVel * boost * dt;

        if (boostTimer > 0f) boostTimer -= dt;

        x = cx + (float)Math.cos(angle) * orbitRadius;
        y = cy + (float)Math.sin(angle) * orbitRadius;
    }

    public boolean takeHit() {
        if (shield > 0) {
            shield--;
            return false;
        }
        lives--;
        return lives <= 0;
    }
}