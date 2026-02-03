package ir.pouya.orbitdash2026.data.repo;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import java.util.ArrayList;
import java.util.List;

import ir.pouya.orbitdash2026.data.db.ScoreDbHelper;
import ir.pouya.orbitdash2026.data.db.ScoreItem;

public class ScoreRepository {

    private final ScoreDbHelper helper;

    public ScoreRepository(Context ctx) {
        helper = new ScoreDbHelper(ctx.getApplicationContext());
    }

    public void insert(int score, int durationSec) {
        SQLiteDatabase db = helper.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put(ScoreDbHelper.COL_SCORE, score);
        cv.put(ScoreDbHelper.COL_DURATION, durationSec);
        cv.put(ScoreDbHelper.COL_CREATED, System.currentTimeMillis());
        db.insert(ScoreDbHelper.TABLE, null, cv);
        db.close();
    }

    public List<ScoreItem> top10() {
        SQLiteDatabase db = helper.getReadableDatabase();

        List<ScoreItem> list = new ArrayList<>();
        Cursor c = db.query(
                ScoreDbHelper.TABLE,
                new String[]{ScoreDbHelper.COL_ID, ScoreDbHelper.COL_SCORE, ScoreDbHelper.COL_DURATION, ScoreDbHelper.COL_CREATED},
                null, null, null, null,
                ScoreDbHelper.COL_SCORE + " DESC",
                "10"
        );

        try {
            int iId = c.getColumnIndexOrThrow(ScoreDbHelper.COL_ID);
            int iScore = c.getColumnIndexOrThrow(ScoreDbHelper.COL_SCORE);
            int iDur = c.getColumnIndexOrThrow(ScoreDbHelper.COL_DURATION);
            int iCreated = c.getColumnIndexOrThrow(ScoreDbHelper.COL_CREATED);

            while (c.moveToNext()) {
                list.add(new ScoreItem(
                        c.getLong(iId),
                        c.getInt(iScore),
                        c.getInt(iDur),
                        c.getLong(iCreated)
                ));
            }
        } finally {
            c.close();
            db.close();
        }
        return list;
    }
}