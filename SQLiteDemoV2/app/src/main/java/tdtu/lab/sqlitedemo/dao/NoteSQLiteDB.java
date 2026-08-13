package tdtu.lab.sqlitedemo.dao;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;

public class NoteSQLiteDB extends SQLiteOpenHelper {
    private static final String DATABASE_NAME = "Note_Manager.db";
    private static final int DATABASE_VERSION = 2;

    private static final String TAG = "SQLite";

    public NoteSQLiteDB(Context context)  {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase sqLiteDatabase) {
        Log.i(TAG, "MyDatabaseHelper.onCreate ... ");

        // Script.
        String script = "CREATE TABLE " + NoteDAO.TABLE_NOTE + "("
                + NoteDAO.COLUMN_NOTE_ID + " INTEGER PRIMARY KEY," + NoteDAO.COLUMN_NOTE_TITLE + " TEXT,"
                + NoteDAO.COLUMN_NOTE_CONTENT + " TEXT" + ")";

        sqLiteDatabase.execSQL(script);
    }

    @Override
    public void onUpgrade(SQLiteDatabase sqLiteDatabase, int oldVersion, int newVersion) {
        Log.i(TAG, "MyDatabaseHelper.onUpgrade ... ");
        // Drop older table if existed
        sqLiteDatabase.execSQL("DROP TABLE IF EXISTS " + NoteDAO.TABLE_NOTE);

        // Create tables again
        onCreate(sqLiteDatabase);
    }
}
