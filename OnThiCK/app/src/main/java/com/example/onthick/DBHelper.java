package com.example.onthick;

import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.support.annotation.Nullable;

public class DBHelper extends SQLiteOpenHelper {
    private static final String dbname="DuLieuSoSanh.db";
    public DBHelper(@Nullable Context context) {
        super(context, dbname, null, 1);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String qry="create table data (id integer primary key autoincrement, user text , so_a text, so_b text, so_lon_hon text)";
        db.execSQL(qry);
        System.out.println("Tạo cơ sở dữ liệu thành công");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS data");
        onCreate(db);
    }

    public String addRecord(String p1, String p2, String p3, String p4)
    {
        SQLiteDatabase db=this.getWritableDatabase();

        ContentValues cv=new ContentValues();
        cv.put("user",p1);
        cv.put("so_a",p2);
        cv.put("so_b",p3);
        cv.put("so_lon_hon",p4);

        long res=db.insert("data",null,cv);

        if(res==-1)
            return "Thêm thất bại";
        else
            return "Thêm thành công";
    }
}
