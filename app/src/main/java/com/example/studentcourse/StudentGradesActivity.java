package com.example.studentcourse;

import android.os.Bundle;
import android.widget.ListView;
import android.widget.TextView;
import android.app.Activity;
import java.util.ArrayList;
import java.util.List;

public class StudentGradesActivity extends Activity {

    private UserSession userSession;
    private EnrollmentDAO enrollmentDAO;
    private ListView lvGrades;
    private TextView tvAverage;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_student_grades);

        userSession = new UserSession(this);
        enrollmentDAO = new EnrollmentDAO(this);
        lvGrades = findViewById(R.id.lv_grades);
        tvAverage = findViewById(R.id.tv_average);

        loadGrades();
    }

    private void loadGrades() {
        String studentId = userSession.getUserId();
        List<EnrollmentDAO.GradeInfo> gradeInfos = enrollmentDAO.getGradesByStudentId(studentId);

        List<Course> courses = new ArrayList<>();
        List<Float> grades = new ArrayList<>();
        float totalGrade = 0;
        int count = 0;

        for (EnrollmentDAO.GradeInfo info : gradeInfos) {
            Course course = new Course(info.getCourseId(), info.getCourseName(), info.getCredits());
            courses.add(course);
            grades.add(info.getGrade());

            if (info.getGrade() >= 0) {
                totalGrade += info.getGrade();
                count++;
            }
        }

        CourseAdapter adapter = new CourseAdapter(getLayoutInflater(), courses, grades);
        lvGrades.setAdapter(adapter);

        if (count > 0) {
            float average = totalGrade / count;
            tvAverage.setText(String.format("%.2f", average));
        } else {
            tvAverage.setText("--");
        }
    }
}
