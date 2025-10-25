package com.example.puppalatedogfood;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

import com.example.puppalatedogfood.UserPackage.User;

public class DataBaseHelper extends SQLiteOpenHelper {
    private static final String DATABASE_NAME = "puppalate_db";
    private static final int DATABASE_VERSION = 5;

    private static final String CREATE_USER_TABLE = "CREATE TABLE users(userid INTEGER PRIMARY KEY AUTOINCREMENT," +
            "firstname TEXT," +
            "lastname TEXT," +
            "email TEXT," +
            "password TEXT," +
            "address TEXT," +
            "usertype TEXT," +
            "payment TEXT);";

    private static final String CREATE_ITEM_TABLE = "CREATE TABLE item(itemid INTEGER PRIMARY KEY AUTOINCREMENT," +
            "itemname TEXT," +
            "itemprice TEXT," +
            "quantity TEXT);";

    private static final String CREATE_ORDER_TABLE = "CREATE TABLE orders(orderid INTEGER PRIMARY KEY AUTOINCREMENT," +
            "userid INTEGER," +
            "orderdate TEXT," +
            "totalprice TEXT," +
            "FOREIGN KEY(userid) REFERENCES users(userid));";

    private static final String CREATE_ORDER_DETAILS_TABLE = "CREATE TABLE order_details(" +
            "detailid INTEGER PRIMARY KEY AUTOINCREMENT," +
            "orderid INTEGER," +
            "userid INTEGER," +
            "customername TEXT," +
            "itemname TEXT," +
            "itemprice TEXT," +
            "itemquantity INTEGER," +
            "totalprice TEXT," +
            "FOREIGN KEY(orderid) REFERENCES orders(orderid)," +
            "FOREIGN KEY(userid) REFERENCES users(userid));";

    public DataBaseHelper(@Nullable Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(CREATE_USER_TABLE);
        db.execSQL(CREATE_ITEM_TABLE);
        db.execSQL(CREATE_ORDER_TABLE);
        db.execSQL(CREATE_ORDER_DETAILS_TABLE);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        if (oldVersion < 2) {
            db.execSQL("ALTER TABLE users ADD COLUMN address TEXT;");
        }
        if (oldVersion < 3) {
            db.execSQL("ALTER TABLE users ADD COLUMN payment TEXT;");
        }
        if (oldVersion < 4) {
            db.execSQL(CREATE_ORDER_TABLE);
        }
        if (oldVersion < 5) {
            db.execSQL(CREATE_ORDER_DETAILS_TABLE);
        }
    }

    public SQLiteDatabase openDB() {
        return this.getWritableDatabase();
    }

    public User getUserByEmail(String email) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = null;
        User user = null;

        try {
            cursor = db.query("users",
                    new String[]{"userid", "firstname", "lastname", "email", "password", "usertype", "address", "payment"},
                    "email = ?",
                    new String[]{email}, null, null, null, null);

            if (cursor != null && cursor.moveToFirst()) {
                user = new User(
                        cursor.getInt(cursor.getColumnIndexOrThrow("userid")),
                        cursor.getString(cursor.getColumnIndexOrThrow("firstname")),
                        cursor.getString(cursor.getColumnIndexOrThrow("lastname")),
                        cursor.getString(cursor.getColumnIndexOrThrow("email")),
                        cursor.getString(cursor.getColumnIndexOrThrow("password")),
                        cursor.getString(cursor.getColumnIndexOrThrow("usertype")),
                        cursor.getString(cursor.getColumnIndexOrThrow("address")),
                        cursor.getString(cursor.getColumnIndexOrThrow("payment"))
                );
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if (cursor != null) {
                cursor.close();
            }
        }

        return user;
    }

    public boolean updateUserProfile(String email, ContentValues values) {
        SQLiteDatabase db = this.getWritableDatabase();
        int rowsAffected = db.update("users", values, "email = ?", new String[]{email});
        return rowsAffected > 0;
    }

    public long insertOrder(int userId, String orderDate, String totalPrice) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("userid", userId);
        values.put("orderdate", orderDate);
        values.put("totalprice", totalPrice);

        return db.insert("orders", null, values);
    }

    public long insertOrderDetail(int orderId, int userId, String customerName, String itemName, String itemPrice, int itemQuantity, String totalPrice) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("orderid", orderId);
        values.put("userid", userId);
        values.put("customername", customerName);
        values.put("itemname", itemName);
        values.put("itemprice", itemPrice);
        values.put("itemquantity", itemQuantity);
        values.put("totalprice", totalPrice);

        return db.insert("order_details", null, values);
    }
}
