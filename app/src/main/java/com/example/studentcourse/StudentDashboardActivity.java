package com.example.studentcourse;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.app.Activity;
import android.widget.Toast;

public class StudentDashboardActivity extends Activity {

    private UserSession userSession;
    private StudentDAO studentDAO;
    private TextView tvWelcome, tvStudentInfo;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_student_dashboard);

        userSession = new UserSession(this);
        studentDAO = new StudentDAO(this);

        tvWelcome = findViewById(R.id.tv_welcome);
        tvStudentInfo = findViewById(R.id.tv_student_info);

        Button btnLogout = findViewById(R.id.btn_logout);
        Button btnMyCourses = findViewById(R.id.btn_my_courses);
        Button btnSelectCourse = findViewById(R.id.btn_select_course);
        Button btnMyGrades = findViewById(R.id.btn_my_grades);
        Button btnUpdateProfile = findViewById(R.id.btn_update_profile);

        loadStudentInfo();

        btnMyCourses.setOnClickListener(v -> {
            Intent intent = new Intent(StudentDashboardActivity.this, StudentMyCoursesActivity.class);
            startActivity(intent);
        });

        btnSelectCourse.setOnClickListener(v -> {
            Intent intent = new Intent(StudentDashboardActivity.this, StudentSelectCourseActivity.class);
            startActivity(intent);
        });

        btnMyGrades.setOnClickListener(v -> {
            Intent intent = new Intent(StudentDashboardActivity.this, StudentGradesActivity.class);
            startActivity(intent);
        });

        btnUpdateProfile.setOnClickListener(v -> {
            Intent intent = new Intent(StudentDashboardActivity.this, StudentProfileActivity.class);
            startActivity(intent);
        });

        btnLogout.setOnClickListener(v -> {
            userSession.clearSession();
            Toast.makeText(this, "已退出登录", Toast.LENGTH_SHORT).show();
            Intent intent = new Intent(StudentDashboardActivity.this, LoginActivity.class);
            startActivity(intent);
            finish();
        });
    }

    private void loadStudentInfo() {
        String studentId = userSession.getUserId();
        Student student = studentDAO.getStudent(studentId);

        if (student != null) {
            tvWelcome.setText("欢迎，" + student.getName());
            tvStudentInfo.setText(
                    "学号: " + student.getStudentId() + "\n" +
                    "姓名: " + student.getName() + "\n" +
                    "性别: " + student.getGender() + "\n" +
                    "年龄: " + student.getAge() + "\n" +
                    "电话: " + student.getPhone()
            );
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadStudentInfo();
    }
}
