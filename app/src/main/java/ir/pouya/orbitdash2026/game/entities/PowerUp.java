package ir.pouya.orbitdash2026.game.entities;

public class PowerUp extends Entity {
    public final PowerUpType type;
    public PowerUp(float x, float y, PowerUpType type) {
        super(x, y, 14f);
        this.type = type;
    }
}