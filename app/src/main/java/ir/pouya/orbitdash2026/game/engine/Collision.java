package ir.pouya.orbitdash2026.game.engine;

public final class Collision {
    private Collision(){}

    public static boolean circle(float x1,float y1,float r1,float x2,float y2,float r2){
        float rr = r1 + r2;
        return Vector2.dist2(x1,y1,x2,y2) <= rr*rr;
    }
}