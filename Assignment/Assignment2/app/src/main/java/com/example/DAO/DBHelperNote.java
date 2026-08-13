package com.example.DAO;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import androidx.annotation.Nullable;

public class DBHelperNote extends SQLiteOpenHelper {
    private static final String dbname = "AppNote.db";
    private static final String SQL_CREATE_TABLE_NOTE = "create table Note (id integer primary key autoincrement, title text, time text, content text, img text)";

    public DBHelperNote(@Nullable Context context) {
        super(context, dbname, null, 1);
    }
    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(SQL_CREATE_TABLE_NOTE);
        System.out.println("Tạo bảng thành công");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS Note");

        onCreate(db);
    }

    public Cursor getDataNote() {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("Select * from Note", null);
        return cursor;
    }

    public String addRecordNote(String p1, String p2, String p3, String p4) {
        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues cv = new ContentValues();
        cv.put("title", p1);
        cv.put("time", p2);
        cv.put("content", p3);
        cv.put("img", p4);

        long res = db.insert("Note", null, cv);
        if (res == -1)
            return "Thêm dữ liệu thất bại";
        else
            return "Thêm dữ liệu thành công";
    }

    public String updateRecordNote(int id, String p1, String p2, String p3, String p4) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put("title", p1);
        cv.put("time", p2);
        cv.put("content", p3);
        cv.put("img", p4);

        int res = db.update("Note", cv, "id=" + id, null);
        if (res == -1)
            return "Sửa dữ liệu thất bại";
        else
            return "Sửa dữ liệu thành công";
    }

    public String deleteRecordNote(int id) {
        SQLiteDatabase db = this.getWritableDatabase();

        long res = db.delete("Note", "id=" + id, null);
        if (res == -1)
            return "Xóa dữ liệu thất bại";
        else
            return "Xóa dữ liệu thành công";
    }
}
