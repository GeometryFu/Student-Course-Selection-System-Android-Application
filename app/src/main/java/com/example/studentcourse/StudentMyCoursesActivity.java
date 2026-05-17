package com.example.studentcourse;

import android.os.Bundle;
import android.util.Log;
import android.widget.ListView;
import android.widget.Toast;
import android.app.Activity;
import java.util.ArrayList;
import java.util.List;

public class StudentMyCoursesActivity extends Activity {

    private static final String TAG = "StudentMyCourses";
    private UserSession userSession;
    private EnrollmentDAO enrollmentDAO;
    private ListView lvMyCourses;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_student_my_courses);

        try {
            userSession = new UserSession(this);
            enrollmentDAO = new EnrollmentDAO(this);
            lvMyCourses = findViewById(R.id.lv_my_courses);

            Log.d(TAG, "Activity created, userSession: " + userSession.getUserId());
            loadMyCourses();
        } catch (Exception e) {
            Log.e(TAG, "Error in onCreate", e);
            Toast.makeText(this, "加载课程失败: " + e.getMessage(), Toast.LENGTH_LONG).show();
            finish();
        }
    }

    private void loadMyCourses() {
        try {
            String studentId = userSession.getUserId();
            Log.d(TAG, "Loading courses for student: " + studentId);
            
            List<Course> courses = enrollmentDAO.getCoursesByStudentId(studentId);
            Log.d(TAG, "Found " + courses.size() + " courses");

            List<Float> grades = new ArrayList<>();
            for (Course course : courses) {
                float grade = enrollmentDAO.getGrade(studentId, course.getCourseId());
                grades.add(grade);
            }

            CourseAdapter adapter = new CourseAdapter(getLayoutInflater(), courses, grades);
            lvMyCourses.setAdapter(adapter);
            
            if (courses.isEmpty()) {
                Toast.makeText(this, "暂无课程，请先选课", Toast.LENGTH_SHORT).show();
            }
        } catch (Exception e) {
            Log.e(TAG, "Error loading courses", e);
            Toast.makeText(this, "加载课程失败: " + e.getMessage(), Toast.LENGTH_LONG).show();
        }
    }
}
