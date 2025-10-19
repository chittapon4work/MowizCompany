package com.example.mowizcompany;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DBhelper extends SQLiteOpenHelper {
    public static final String DB_name = "MowizCompany.db";
    // ตารางพนักงาน start //
    public static final String EMPLOYEE_TABLE = "emp_table"; // ชื่อตารางพนักงาน //
    public static final String COL_ID = "id";
    public static final String COL_FIRST_NAME = "first_name";
    public static final String COL_LAST_NAME = "last_name";
    public static final String COL_PASSWORD = "password";
    public static final String COL_TEL = "tel";
    public static final String COL_EMAIL = "email";
    public static final String COL_ROLE = "role";

    // ตารางพนักงาน end //
    public DBhelper(Context context) {
        super(context, DB_name, null, 2); // เวอร์ชันฐานข้อมูล
    }

    @Override // สร้างตารงางพนักงาน //
    public void onCreate(SQLiteDatabase db) {
        String CREATE_EMPLOYEE_TABLE = "CREATE TABLE " + EMPLOYEE_TABLE + " (" +
                COL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COL_FIRST_NAME + " TEXT, " +
                COL_LAST_NAME + " TEXT, " +
                COL_PASSWORD + " TEXT, " +
                COL_TEL + " TEXT, " +
                COL_EMAIL + " TEXT UNIQUE, " +
                COL_ROLE + " TEXT)";
        db.execSQL(CREATE_EMPLOYEE_TABLE);
    }
    @Override // อัพเกรดตารางพนักงาน //
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + EMPLOYEE_TABLE);
        onCreate(db);
    }
    public boolean checkLogin(String email, String password) { // ตรวจสอบอีเมลและรหัสผ่าน ว่าถูกต้องหรือไม่ มีในฐานข้อมูลหรือเปล่า //
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + EMPLOYEE_TABLE +
                        " WHERE " + COL_EMAIL + " = ? AND " + COL_PASSWORD + " = ?",
                new String[]{email, password});
        boolean result = cursor.getCount() > 0;
        cursor.close();
        return result; // คืนค่าผลลัพธ์การตรวจสอบ //
    }
    public String getRoleByEmail(String email) { // ดึงข้อมูลบทบาทของพนักงานตามอีเมล //
        SQLiteDatabase db = this.getReadableDatabase();
        String role = null;
        Cursor cursor = db.rawQuery("SELECT role FROM " + EMPLOYEE_TABLE +
                " WHERE " + COL_EMAIL + " = ?", new String[]{email});
        if (cursor.moveToFirst()) {
            role = cursor.getString(0);
        }
        cursor.close();
        return role;
    }
    public boolean isEmailExists(String email) { // ตรวจสอบว่าอีเมลมีอยู่ในฐานข้อมูลหรือไม่ //
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + EMPLOYEE_TABLE + " WHERE " + COL_EMAIL + " = ?",
                new String[]{email});
        boolean exists = cursor.getCount() > 0;
        cursor.close();
        return exists;
    }
    public boolean insertData(String Name, String last_Name, String Password, String Tel, String Email, String Role) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put(COL_FIRST_NAME, Name);
        contentValues.put(COL_LAST_NAME, last_Name);
        contentValues.put(COL_PASSWORD, Password);
        contentValues.put(COL_TEL, Tel);
        contentValues.put(COL_EMAIL, Email);
        contentValues.put(COL_ROLE, Role);
        return db.insert(EMPLOYEE_TABLE, null, contentValues) != -1;
    }
}