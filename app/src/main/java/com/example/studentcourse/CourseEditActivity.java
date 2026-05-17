package com.example.studentcourse;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import android.app.Activity;

public class CourseEditActivity extends Activity {

    private CourseDAO courseDAO;
    private EditText etCourseId, etCourseName, etCourseCredits;
    private String editCourseId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_course_edit);

        courseDAO = new CourseDAO(this);
        etCourseId = findViewById(R.id.et_course_id);
        etCourseName = findViewById(R.id.et_course_name);
        etCourseCredits = findViewById(R.id.et_course_credits);
        Button btnSaveCourse = findViewById(R.id.btn_save_course);

        editCourseId = getIntent().getStringExtra("course_id");

        if (editCourseId != null) {
            setTitle("编辑课程");
            loadCourseInfo();
        } else {
            setTitle("添加课程");
        }

        btnSaveCourse.setOnClickListener(v -> saveCourse());
    }

    private void loadCourseInfo() {
        Course course = courseDAO.getCourse(editCourseId);
        if (course != null) {
            etCourseId.setText(course.getCourseId());
            etCourseId.setEnabled(false);
            etCourseName.setText(course.getCourseName());
            etCourseCredits.setText(String.valueOf(course.getCredits()));
        }
    }

    private void saveCourse() {
        String courseId = etCourseId.getText().toString().trim();
        String courseName = etCourseName.getText().toString().trim();
        String creditsStr = etCourseCredits.getText().toString().trim();

        if (TextUtils.isEmpty(courseId) || TextUtils.isEmpty(courseName) || TextUtils.isEmpty(creditsStr)) {
            Toast.makeText(this, "请填写完整信息", Toast.LENGTH_SHORT).show();
            return;
        }

        float credits = Float.parseFloat(creditsStr);
        Course course = new Course(courseId, courseName, credits);

        boolean success;
        if (editCourseId != null) {
            success = courseDAO.updateCourse(course);
        } else {
            success = courseDAO.addCourse(course);
        }

        if (success) {
            Toast.makeText(this, editCourseId != null ? "更新成功" : "添加成功", Toast.LENGTH_SHORT).show();
            finish();
        } else {
            Toast.makeText(this, editCourseId != null ? "更新失败" : "添加失败（课程号可能已存在）", Toast.LENGTH_SHORT).show();
        }
    }
}
