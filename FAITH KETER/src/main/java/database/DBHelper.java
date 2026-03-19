package database;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DBHelper extends SQLiteOpenHelper {

    public DBHelper(Context context) {
        super(context, "HospitalDB", null, 1);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {

        // Users table
        db.execSQL("CREATE TABLE users(id INTEGER PRIMARY KEY AUTOINCREMENT, email TEXT, password TEXT, role TEXT)");

        // Services table
        db.execSQL("CREATE TABLE services(id TEXT PRIMARY KEY, name TEXT)");

        // Requests table
        db.execSQL("CREATE TABLE requests(id INTEGER PRIMARY KEY AUTOINCREMENT, service_id TEXT, notes TEXT, ward TEXT, bed TEXT)");

        // Insert default services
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

    // Register user
    public boolean registerUser(String email, String password) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();

        cv.put("email", email);
        cv.put("password", password);
        cv.put("role", "user");

        long result = db.insert("users", null, cv);
        return result != -1;
    }

    // Login check
    public boolean checkUser(String email, String password) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery(
                "SELECT * FROM users WHERE email=? AND password=?",
                new String[]{email, password}
        );
        return cursor.getCount() > 0;
    }

    // Add request
    public void addRequest(String serviceId, String notes, String ward, String bed) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();

        cv.put("service_id", serviceId);
        cv.put("notes", notes);
        cv.put("ward", ward);
        cv.put("bed", bed);

        db.insert("requests", null, cv);
    }
}