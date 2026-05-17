package com.example.studentcourse;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.app.Activity;
import android.widget.Toast;

public class TeacherDashboardActivity extends Activity {

    private UserSession userSession;
    private TextView tvWelcome, tvTeacherInfo;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_teacher_dashboard);

        userSession = new UserSession(this);

        tvWelcome = findViewById(R.id.tv_welcome);
        tvTeacherInfo = findViewById(R.id.tv_teacher_info);

        Button btnLogout = findViewById(R.id.btn_logout);
        Button btnStudentManage = findViewById(R.id.btn_student_manage);
        Button btnCourseManage = findViewById(R.id.btn_course_manage);
        Button btnEnrollmentManage = findViewById(R.id.btn_enrollment_manage);
        Button btnGradeQuery = findViewById(R.id.btn_grade_query);
        Button btnStatistics = findViewById(R.id.btn_statistics);

        loadTeacherInfo();

        btnStudentManage.setOnClickListener(v -> {
            Intent intent = new Intent(TeacherDashboardActivity.this, StudentManageActivity.class);
            startActivity(intent);
        });

        btnCourseManage.setOnClickListener(v -> {
            Intent intent = new Intent(TeacherDashboardActivity.this, CourseManageActivity.class);
            startActivity(intent);
        });

        btnEnrollmentManage.setOnClickListener(v -> {
            Intent intent = new Intent(TeacherDashboardActivity.this, EnrollmentManageActivity.class);
            startActivity(intent);
        });

        btnGradeQuery.setOnClickListener(v -> {
            Intent intent = new Intent(TeacherDashboardActivity.this, GradeQueryActivity.class);
            startActivity(intent);
        });

        btnStatistics.setOnClickListener(v -> {
            Intent intent = new Intent(TeacherDashboardActivity.this, StatisticsActivity.class);
            startActivity(intent);
        });

        btnLogout.setOnClickListener(v -> {
            userSession.clearSession();
            Toast.makeText(this, "已退出登录", Toast.LENGTH_SHORT).show();
            Intent intent = new Intent(TeacherDashboardActivity.this, LoginActivity.class);
            startActivity(intent);
            finish();
        });
    }

    private void loadTeacherInfo() {
        String teacherId = userSession.getUserId();
        tvWelcome.setText("欢迎，教师");
        tvTeacherInfo.setText("工号: " + teacherId);
    }
}
