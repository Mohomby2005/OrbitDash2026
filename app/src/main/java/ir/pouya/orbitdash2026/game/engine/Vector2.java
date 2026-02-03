package ir.pouya.orbitdash2026.game.engine;

public class Vector2 {
    public float x, y;
    public Vector2() { this(0,0); }
    public Vector2(float x, float y) { this.x = x; this.y = y; }

    public Vector2 add(Vector2 o) { x += o.x; y += o.y; return this; }
    public Vector2 mul(float k) { x *= k; y *= k; return this; }
    public Vector2 set(float nx, float ny) { x = nx; y = ny; return this; }

    public static float dist2(float x1,float y1,float x2,float y2){
        float dx=x1-x2, dy=y1-y2; return dx*dx+dy*dy;
    }
}