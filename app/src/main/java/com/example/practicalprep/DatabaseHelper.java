package com.example.practicalprep;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;

public class DatabaseHelper extends SQLiteOpenHelper {
    static final String DB_NAME = "StudentDB";
    static final String TABLE_NAME = "Student";
    static final String COL_ROLL = "rollno";
    static final String COL_NAME = "name";
    static final String COL_BRANCH = "branch";
    static final String COL_MARKS = "marks";
    static final String COL_PER = "per";
    static final int DB_VERSION = 1;

    public DatabaseHelper(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase sqLiteDatabase) {
        String createTable = "CREATE TABLE " + TABLE_NAME + "(" +
                COL_ROLL + " INTEGER PRIMARY KEY," +
                COL_NAME + " TEXT," +
                COL_BRANCH + " TEXT," +
                COL_MARKS + " INTEGER," +
                COL_PER + " FLOAT)";
        sqLiteDatabase.execSQL(createTable);
        Log.d("DatabaseHelper", "Table created: " + createTable);
    }

    @Override
    public void onUpgrade(SQLiteDatabase sqLiteDatabase, int oldVersion, int newVersion) {
        sqLiteDatabase.execSQL("DROP TABLE IF EXISTS " + TABLE_NAME);
        onCreate(sqLiteDatabase);
    }

    // Helper method to insert data
    public boolean insertData(int roll, String name, String branch, int marks, float per) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put(COL_ROLL, roll);
        contentValues.put(COL_NAME, name);
        contentValues.put(COL_BRANCH, branch);
        contentValues.put(COL_MARKS, marks);
        contentValues.put(COL_PER, per);
        long result = db.insert(TABLE_NAME, null, contentValues);
        return result != -1;
    }

    // Helper method to view data
    public Cursor getAllData() {
        SQLiteDatabase db = this.getWritableDatabase();
        return db.rawQuery("SELECT * FROM " + TABLE_NAME, null);
    }
}
