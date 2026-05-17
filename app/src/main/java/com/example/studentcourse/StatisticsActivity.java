package com.example.studentcourse;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.TextView;
import android.app.Activity;
import java.util.ArrayList;
import java.util.List;

public class StatisticsActivity extends Activity {

    private DBHelper dbHelper;
    private TextView tvBasicStats;
    private ListView lvCourseStats;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_statistics);

        dbHelper = new DBHelper(this);
        tvBasicStats = findViewById(R.id.tv_basic_stats);
        lvCourseStats = findViewById(R.id.lv_course_stats);

        loadBasicStats();
        loadCourseStats();
    }

    private void loadBasicStats() {
        SQLiteDatabase db = dbHelper.getReadableDatabase();

        Cursor studentCursor = db.rawQuery("SELECT COUNT(*) FROM " + DBHelper.TABLE_STUDENT, null);
        int studentCount = 0;
        if (studentCursor.moveToFirst()) {
            studentCount = studentCursor.getInt(0);
        }
        studentCursor.close();

        Cursor courseCursor = db.rawQuery("SELECT COUNT(*) FROM " + DBHelper.TABLE_COURSE, null);
        int courseCount = 0;
        if (courseCursor.moveToFirst()) {
            courseCount = courseCursor.getInt(0);
        }
        courseCursor.close();

        Cursor enrollmentCursor = db.rawQuery("SELECT COUNT(*) FROM " + DBHelper.TABLE_ENROLLMENT, null);
        int enrollmentCount = 0;
        if (enrollmentCursor.moveToFirst()) {
            enrollmentCount = enrollmentCursor.getInt(0);
        }
        enrollmentCursor.close();

        tvBasicStats.setText("学生总数: " + studentCount + "\n" +
                "课程总数: " + courseCount + "\n" +
                "选课记录总数: " + enrollmentCount);
    }

    private void loadCourseStats() {
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        String query = "SELECT c." + DBHelper.COLUMN_COURSE_ID + ", c." + DBHelper.COLUMN_COURSE_NAME +
                ", COUNT(e." + DBHelper.COLUMN_ENROLLMENT_STUDENT_ID + ") as student_count " +
                "FROM " + DBHelper.TABLE_COURSE + " c " +
                "LEFT JOIN " + DBHelper.TABLE_ENROLLMENT + " e ON c." + DBHelper.COLUMN_COURSE_ID + " = e." + DBHelper.COLUMN_ENROLLMENT_COURSE_ID + " " +
                "GROUP BY c." + DBHelper.COLUMN_COURSE_ID;

        Cursor cursor = db.rawQuery(query, null);
        List<String> items = new ArrayList<>();

        if (cursor.moveToFirst()) {
            do {
                String courseId = cursor.getString(cursor.getColumnIndexOrThrow(DBHelper.COLUMN_COURSE_ID));
                String courseName = cursor.getString(cursor.getColumnIndexOrThrow(DBHelper.COLUMN_COURSE_NAME));
                int studentCount = cursor.getInt(cursor.getColumnIndexOrThrow("student_count"));
                items.add(courseName + " - 选修人数: " + studentCount);
            } while (cursor.moveToNext());
        }
        cursor.close();

        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, items);
        lvCourseStats.setAdapter(adapter);
    }
}
