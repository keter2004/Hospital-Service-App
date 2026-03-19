package com.example.hospitalserviceapp.database.DBHelper;

import android.content.ContentValues;import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DBHelper extends SQLiteOpenHelper {

    public DBHelper(Context context) {
        super(context, "HospitalDB", null, 1);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE users(id INTEGER PRIMARY KEY AUTOINCREMENT, email TEXT, password TEXT, role TEXT)");
        db.execSQL("CREATE TABLE services(id TEXT PRIMARY KEY, name TEXT)");
        db.execSQL("CREATE TABLE requests(id INTEGER PRIMARY KEY AUTOINCREMENT, service_id TEXT, notes TEXT, ward TEXT, bed TEXT)");

        db.execSQL("INSERT INTO services VALUES('CL001','Cleaning')");
        db.execSQL("INSERT INTO services VALUES('EP002','Equipment Assistance')");
        db.execSQL("INSERT INTO services VALUES('LC001','Linen Change')");
        db.execSQL("INSERT INTO services VALUES('PS001','Porter Services')");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS users");
        db.execSQL("DROP TABLE IF EXISTS services");
        db.execSQL("DROP TABLE IF EXISTS requests");
        onCreate(db);
    }

    public boolean checkUser(String email, String password) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM users WHERE email=? AND password=?", new String[]{email, password});
        boolean exists = cursor.getCount() > 0;
        cursor.close();
        return exists;
    }

    public void Request(String string, String string1, String string2, String string3) {
    }
}