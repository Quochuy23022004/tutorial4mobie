package com.example.tutorial4;


import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DatabaseManager extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "StudentDB";
    private static final int DATABASE_VERSION = 1;

    private static final String TABLE_NAME = "StudentInfo";

    private static final String COL_ID = "StudentID";
    private static final String COL_FIRST = "FirstName";
    private static final String COL_LAST = "LastName";
    private static final String COL_YEAR = "YearOfBirth";
    private static final String COL_GENDER = "Gender";

    public DatabaseManager(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {

        String createTable = "CREATE TABLE " + TABLE_NAME + "("
                + COL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
                + COL_FIRST + " TEXT,"
                + COL_LAST + " TEXT,"
                + COL_YEAR + " INTEGER,"
                + COL_GENDER + " TEXT"
                + ")";

        db.execSQL(createTable);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

        db.execSQL("DROP TABLE IF EXISTS " + TABLE_NAME);

        onCreate(db);
    }

    public void addStudent(String firstName, String lastName, int yearOfBirth, String gender) {

        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues values = new ContentValues();

        values.put(COL_FIRST, firstName);
        values.put(COL_LAST, lastName);
        values.put(COL_YEAR, yearOfBirth);
        values.put(COL_GENDER, gender);

        db.insert(TABLE_NAME, null, values);

        db.close();
    }

    public Cursor getAllStudents() {

        SQLiteDatabase db = this.getReadableDatabase();

        String query = "SELECT * FROM " + TABLE_NAME;

        Cursor cursor = db.rawQuery(query, null);

        return cursor;
    }
}