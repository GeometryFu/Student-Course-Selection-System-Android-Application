package com.example.studentcourse;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.app.Activity;

public class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button btnStudentManage = findViewById(R.id.btn_student_manage);
        Button btnCourseManage = findViewById(R.id.btn_course_manage);
        Button btnEnrollmentManage = findViewById(R.id.btn_enrollment_manage);
        Button btnGradeQuery = findViewById(R.id.btn_grade_query);
        Button btnStatistics = findViewById(R.id.btn_statistics);

        btnStudentManage.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, StudentManageActivity.class);
            startActivity(intent);
        });

        btnCourseManage.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, CourseManageActivity.class);
            startActivity(intent);
        });

        btnEnrollmentManage.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, EnrollmentManageActivity.class);
            startActivity(intent);
        });

        btnGradeQuery.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, GradeQueryActivity.class);
            startActivity(intent);
        });

        btnStatistics.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, StatisticsActivity.class);
            startActivity(intent);
        });
    }
}
