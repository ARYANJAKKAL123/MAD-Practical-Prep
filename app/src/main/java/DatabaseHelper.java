import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;
import android.widget.Toast;

public class DatabaseHelper extends SQLiteOpenHelper {
    static final String DB_NAME = "StudentDB";
    static final String TABLE_NAME = "Student";
    static final String COL_ROLL = "rollno";
    static final String COL_NAME = "name";
    static final String COL_BRANCH = "branch";
    static final String COL_MARKS = "marks";
    static final String COL_PER = "per";
    static final int DB_VERSION = 1;
    Context context;

    public DatabaseHelper(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
        this.context = context;
    }

    @Override
    public void onCreate(SQLiteDatabase sqLiteDatabase) {
        String createTable = "create table " + TABLE_NAME + "(" + COL_ROLL + " integer primary key," + COL_NAME + " text," + COL_BRANCH + " text," + COL_MARKS + " integer," + COL_PER + " float)";
        sqLiteDatabase.execSQL(createTable);
        Log.d("Demo", createTable);
        Toast.makeText(context, "Table created", Toast.LENGTH_LONG).show();
    }

    @Override
    public void onUpgrade(SQLiteDatabase sqLiteDatabase, int i, int i1) {
    }
}