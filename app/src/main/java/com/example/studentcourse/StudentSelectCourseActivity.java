package com.example.studentcourse;

import android.app.Activity;
import android.app.AlertDialog;
import android.os.Bundle;
import android.widget.ListView;
import android.widget.Toast;
import java.util.ArrayList;
import java.util.List;

public class StudentSelectCourseActivity extends Activity {

    private UserSession userSession;
    private CourseDAO courseDAO;
    private EnrollmentDAO enrollmentDAO;
    private ListView lvAvailableCourses;
    private List<Course> availableCourses;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_student_select_course);

        userSession = new UserSession(this);
        courseDAO = new CourseDAO(this);
        enrollmentDAO = new EnrollmentDAO(this);
        lvAvailableCourses = findViewById(R.id.lv_available_courses);

        loadAvailableCourses();

        lvAvailableCourses.setOnItemClickListener((parent, view, position, id) -> {
            Course course = availableCourses.get(position);
            confirmEnroll(course);
        });
    }

    private void loadAvailableCourses() {
        String studentId = userSession.getUserId();
        List<Course> allCourses = courseDAO.getAllCourses();
        availableCourses = new ArrayList<>();

        for (Course course : allCourses) {
            if (!enrollmentDAO.isEnrolled(studentId, course.getCourseId())) {
                availableCourses.add(course);
            }
        }

        List<Float> grades = new ArrayList<>();
        for (int i = 0; i < availableCourses.size(); i++) {
            grades.add(null);
        }

        CourseAdapter adapter = new CourseAdapter(getLayoutInflater(), availableCourses, grades);
        lvAvailableCourses.setAdapter(adapter);

        if (availableCourses.isEmpty()) {
            Toast.makeText(this, "所有课程已选完", Toast.LENGTH_SHORT).show();
        }
    }

    private void confirmEnroll(Course course) {
        new AlertDialog.Builder(this)
                .setTitle("确认选课")
                .setMessage("确定要选修 " + course.getCourseName() + " 吗？")
                .setPositiveButton("确定", (dialog, which) -> {
                    enroll(course);
                })
                .setNegativeButton("取消", null)
                .show();
    }

    private void enroll(Course course) {
        String studentId = userSession.getUserId();
        Enrollment enrollment = new Enrollment(studentId, course.getCourseId(), -1);
        boolean success = enrollmentDAO.addEnrollment(enrollment);

        if (success) {
            Toast.makeText(this, "选课成功", Toast.LENGTH_SHORT).show();
            loadAvailableCourses();
        } else {
            Toast.makeText(this, "选课失败", Toast.LENGTH_SHORT).show();
        }
    }
}
