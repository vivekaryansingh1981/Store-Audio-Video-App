package com.example.storeaudiovideoapp;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.util.ArrayList;
import java.util.List;

public class DBHelper extends SQLiteOpenHelper {
    private static final String DB_NAME = "media.db";
    private static final int DB_VER = 1;
    private static final String TABLE = "media";

    public DBHelper(Context c) { super(c, DB_NAME, null, DB_VER); }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String sql = "CREATE TABLE " + TABLE + " (id INTEGER PRIMARY KEY AUTOINCREMENT, name TEXT, path TEXT, type TEXT)";
        db.execSQL(sql);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldV, int newV) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE);
        onCreate(db);
    }

    public long addMedia(MediaModel m) {
        SQLiteDatabase db = getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put("name", m.getName());
        cv.put("path", m.getPath());
        cv.put("type", m.getType());
        long id = db.insert(TABLE, null, cv);
        db.close();
        return id;
    }

    public List<MediaModel> getAll() {
        List<MediaModel> list = new ArrayList<>();
        SQLiteDatabase db = getReadableDatabase();
        Cursor c = db.rawQuery("SELECT id, name, path, type FROM " + TABLE + " ORDER BY id DESC", null);
        if (c.moveToFirst()) {
            do {
                MediaModel m = new MediaModel();
                m.setId(c.getInt(0));
                m.setName(c.getString(1));
                m.setPath(c.getString(2));
                m.setType(c.getString(3));
                list.add(m);
            } while (c.moveToNext());
        }
        c.close();
        db.close();
        return list;
    }
}
