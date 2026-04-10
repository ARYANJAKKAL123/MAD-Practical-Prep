package com.example.practicalprep;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    EditText etRoll, etName, etBranch, etMarks, etPer, etSerachRoll;
    Button btnAdd, btnSearch, btnDelete;
    DatabaseHelper helper;
    SQLiteDatabase db;
    TextView resulttt;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        etRoll = findViewById(R.id.etRoll);
        etName = findViewById(R.id.etName);
        etBranch = findViewById(R.id.etBranch);
        etMarks = findViewById(R.id.etMarks);
        etPer = findViewById(R.id.etPer);
        etSerachRoll = findViewById(R.id.etSearchRoll);
        btnAdd = findViewById(R.id.btnAddStudent);
        btnSearch = findViewById(R.id.btnSearch);
        btnDelete = findViewById(R.id.btnDelete);

        helper = new DatabaseHelper(this);
        db = helper.getWritableDatabase();

        btnAdd.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                try {
                    int roll = Integer.parseInt(etRoll.getText().toString());
                    String name = etName.getText().toString();
                    String branch = etBranch.getText().toString();
                    int marks = Integer.parseInt(etMarks.getText().toString());
                    float per = Float.parseFloat(etPer.getText().toString());

                    ContentValues cval = new ContentValues();
                    cval.put(DatabaseHelper.COL_ROLL, roll);
                    cval.put(DatabaseHelper.COL_NAME, name);
                    cval.put(DatabaseHelper.COL_BRANCH, branch);
                    cval.put(DatabaseHelper.COL_MARKS, marks);
                    cval.put(DatabaseHelper.COL_PER, per);

                    long l = db.insert(DatabaseHelper.TABLE_NAME, null, cval);
                    if (l > 0) {
                        Toast.makeText(MainActivity.this, "Row inserted", Toast.LENGTH_LONG).show();
                    }
                } catch (Exception e) {
                    Toast.makeText(MainActivity.this, "Error: " + e.getMessage(), Toast.LENGTH_LONG).show();
                }
            }
        });

        btnSearch.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                try {
                    String data = "";
                    int roll = Integer.parseInt(etSerachRoll.getText().toString());
                    String[] col = {DatabaseHelper.COL_ROLL, DatabaseHelper.COL_NAME, DatabaseHelper.COL_BRANCH,
                            DatabaseHelper.COL_MARKS, DatabaseHelper.COL_PER};
                    
                    Cursor c = db.query(DatabaseHelper.TABLE_NAME, col, DatabaseHelper.COL_ROLL + "=?",
                            new String[]{String.valueOf(roll)}, null, null, null);
                    
                    if (c.moveToFirst()) {
                        data = "Roll: " + c.getInt(0) + "\nName: " + c.getString(1) + 
                               "\nBranch: " + c.getString(2) + "\nMarks: " + c.getInt(3) + 
                               "\nPer: " + c.getFloat(4);
                        Toast.makeText(MainActivity.this, data, Toast.LENGTH_LONG).show();
                    } else {
                        Toast.makeText(MainActivity.this, "No record found", Toast.LENGTH_LONG).show();
                    }
                    c.close();
                } catch (Exception e) {
                    Toast.makeText(MainActivity.this, "Error: " + e.getMessage(), Toast.LENGTH_LONG).show();
                }
            }
        });

        btnDelete.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                try {
                    int roll = Integer.parseInt(etSerachRoll.getText().toString());
                    int i = db.delete(DatabaseHelper.TABLE_NAME, DatabaseHelper.COL_ROLL + "=?",
                            new String[]{String.valueOf(roll)});
                    if (i > 0) {
                        Toast.makeText(getApplicationContext(), "Deleted student", Toast.LENGTH_LONG).show();
                    } else {
                        Toast.makeText(getApplicationContext(), "Record not found", Toast.LENGTH_LONG).show();
                    }
                } catch (Exception e) {
                    Toast.makeText(MainActivity.this, "Error: " + e.getMessage(), Toast.LENGTH_LONG).show();
                }
            }
        });
    }
}
