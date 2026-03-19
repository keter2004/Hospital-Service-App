package com.example.hospitalserviceapp;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DBHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "HospitalDB";
    private static final int DATABASE_VERSION = 1;

    public DBHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        // 1. Users Table
        db.execSQL("CREATE TABLE users(id INTEGER PRIMARY KEY AUTOINCREMENT, email TEXT, password TEXT, role TEXT)");

        // 2. Services Table (Static list of services)
        db.execSQL("CREATE TABLE services(id TEXT PRIMARY KEY, name TEXT)");

        // 3. Requests Table (Service requests made by users)
        db.execSQL("CREATE TABLE requests(id INTEGER PRIMARY KEY AUTOINCREMENT, service_id TEXT, notes TEXT, ward TEXT, bed TEXT)");

        // Insert Default Services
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

    // --- USER AUTHENTICATION METHODS ---

    public boolean registerUser(String email, String password) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put("email", email);
        cv.put("password", password);
        cv.put("role", "user");
        long result = db.insert("users", null, cv);
        return result != -1;
    }

    public boolean checkUser(String email, String password) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM users WHERE email=? AND password=?", new String[]{email, password});
        boolean exists = cursor.getCount() > 0;
        cursor.close(); // Prevent memory leak
        return exists;
    }

    // --- SERVICE REQUEST METHODS ---

    // IMPORTANT: This replaces "Request_activity" to fix your error
    public boolean addRequest(String serviceId, String notes, String ward, String bed) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put("service_id", serviceId);
        cv.put("notes", notes);
        cv.put("ward", ward);
        cv.put("bed", bed);
        long result = db.insert("requests", null, cv);
        return result != -1;
    }

    // Used by RequestActivity to populate the Spinner (Dropdown)
    public Cursor getAllServices() {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery("SELECT * FROM services", null);
    }

    // Used by AdminActivity to show all requests in the RecyclerView
    public Cursor getAllRequests() {
        SQLiteDatabase db = this.getReadableDatabase();
        // JOIN allows us to see the Service NAME instead of just the ID
        return db.rawQuery("SELECT requests.id, services.name, requests.notes, requests.ward, requests.bed " +
                "FROM requests INNER JOIN services ON requests.service_id = services.id", null);
    }
}