package com.example.a20210305053_carrental;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DatabaseHelper extends SQLiteOpenHelper {


    private static final String DATABASE_NAME = "CarRental.db";
    private static final int DATABASE_VERSION = 1;
    private static final String TABLE_NAME = "cars";


    private static final String COL_ID = "id";
    private static final String COL_BRAND = "brand";
    private static final String COL_MODEL = "model";
    private static final String COL_PRICE = "price";
    private static final String COL_IS_RENTED = "is_rented"; // 0: Hayır, 1: Evet

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        // Tabloyu oluşturan SQL sorgusu
        String createTable = "CREATE TABLE " + TABLE_NAME + " (" +
                COL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COL_BRAND + " TEXT, " +
                COL_MODEL + " TEXT, " +
                COL_PRICE + " REAL, " +
                "image_type INTEGER DEFAULT 0, " +
                COL_IS_RENTED + " INTEGER DEFAULT 0," +
                "rented_by TEXT,"+
                "rental_end_date TEXT)";
        db.execSQL(createTable);

        String createUsersTable = "CREATE TABLE users (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "username TEXT, " +
                "password TEXT)";

        db.execSQL(createUsersTable);
    }

    public boolean registerUser(String username, String password) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("username", username);
        values.put("password", password);
        long result = db.insert("users", null, values);
        return result != -1;
    }
    public boolean checkUser(String username, String password) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM users WHERE username = ? AND password = ?", new String[]{username, password});
        boolean exists = cursor.getCount() > 0;
        cursor.close();
        return exists;
    }
    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_NAME);
        onCreate(db);
    }



    // Yeni Araç Ekleme Metodu
    public boolean addCar(String brand, String model, double price, int imageType) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put(COL_BRAND, brand);
        contentValues.put(COL_MODEL, model);
        contentValues.put(COL_PRICE, price);
        contentValues.put("image_type", imageType);
        contentValues.put(COL_IS_RENTED, 0); // Varsayılan olarak kiralanmamış

        long result = db.insert(TABLE_NAME, null, contentValues);
        return result != -1; // Ekleme başarılıysa true döner
    }

    // Tüm Araçları Getirme Metodu
    public Cursor getAllCars() {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery("SELECT * FROM " + TABLE_NAME, null);
    }

    public boolean rentCar(int carId, String username, String endDate) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("is_rented", 1); // 1: Kiralandı
        values.put("rented_by", username);
        values.put("rental_end_date", endDate);
        // ID'si eşleşen satırı güncelle
        int rows = db.update("cars", values, "id = ?", new String[]{String.valueOf(carId)});
        return rows > 0;
    }

    public boolean deleteCar(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        // 'cars' tablosundan, id'si eşleşen satırı sil
        return db.delete("cars", "id = ?", new String[]{String.valueOf(id)}) > 0;
    }
}