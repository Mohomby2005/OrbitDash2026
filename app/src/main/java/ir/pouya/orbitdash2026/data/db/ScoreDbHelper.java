package ir.pouya.orbitdash2026.data.db;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class ScoreDbHelper extends SQLiteOpenHelper {

    public static final String DB_NAME = "orbitdash.db";
    public static final int DB_VERSION = 1;

    public static final String TABLE = "scores";
    public static final String COL_ID = "_id";
    public static final String COL_SCORE = "score";
    public static final String COL_DURATION = "durationSec";
    public static final String COL_CREATED = "createdAt";

    private static final String SQL_CREATE =
            "CREATE TABLE " + TABLE + " (" +
                    COL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    COL_SCORE + " INTEGER NOT NULL, " +
                    COL_DURATION + " INTEGER NOT NULL, " +
                    COL_CREATED + " INTEGER NOT NULL" +
                    ");";

    public ScoreDbHelper(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    }

    @Override public void onCreate(SQLiteDatabase db) {
        db.execSQL(SQL_CREATE);
    }

    @Override public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE);
        onCreate(db);
    }
}