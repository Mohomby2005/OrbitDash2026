package ir.pouya.orbitdash2026.data.db;

public class ScoreItem {
    public long id;
    public int score;
    public int durationSec;
    public long createdAt;

    public ScoreItem(long id, int score, int durationSec, long createdAt) {
        this.id = id;
        this.score = score;
        this.durationSec = durationSec;
        this.createdAt = createdAt;
    }
}