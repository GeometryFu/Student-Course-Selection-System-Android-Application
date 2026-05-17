package com.example.studentcourse;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Spinner;
import android.widget.TextView;
import android.app.Activity;
import java.util.List;

public class GradeQueryActivity extends Activity {

    private StudentDAO studentDAO;
    private EnrollmentDAO enrollmentDAO;
    private Spinner spinnerStudents;
    private ListView lvGrades;
    private TextView tvAverage;
    private List<Student> students;
    private ArrayAdapter<String> studentAdapter, gradeAdapter;
    private List<EnrollmentDAO.GradeInfo> gradeInfos;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_grade_query);

        studentDAO = new StudentDAO(this);
        enrollmentDAO = new EnrollmentDAO(this);

        spinnerStudents = findViewById(R.id.spinner_students_grade);
        lvGrades = findViewById(R.id.lv_grades);
        tvAverage = findViewById(R.id.tv_average);

        loadStudents();

        spinnerStudents.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                if (students != null && position < students.size()) {
                    loadGrades(students.get(position).getStudentId());
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
            }
        });
    }

    private void loadStudents() {
        students = studentDAO.getAllStudents();
        String[] studentItems = new String[students.size()];
        for (int i = 0; i < students.size(); i++) {
            studentItems[i] = students.get(i).toString();
        }
        studentAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, studentItems);
        studentAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerStudents.setAdapter(studentAdapter);

        if (!students.isEmpty()) {
            loadGrades(students.get(0).getStudentId());
        }
    }

    private void loadGrades(String studentId) {
        gradeInfos = enrollmentDAO.getGradesByStudentId(studentId);
        String[] items = new String[gradeInfos.size()];
        float totalGrade = 0;
        int count = 0;

        for (int i = 0; i < gradeInfos.size(); i++) {
            EnrollmentDAO.GradeInfo info = gradeInfos.get(i);
            String gradeStr = info.getGrade() >= 0 ? String.valueOf(info.getGrade()) : "未录入";
            items[i] = info.getCourseName() + " - " + info.getCredits() + "学分 - 成绩: " + gradeStr;

            if (info.getGrade() >= 0) {
                totalGrade += info.getGrade();
                count++;
            }
        }

        gradeAdapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, items);
        lvGrades.setAdapter(gradeAdapter);

        if (count > 0) {
            float average = totalGrade / count;
            tvAverage.setText(String.format("平均分: %.2f", average));
        } else {
            tvAverage.setText("暂无成绩");
        }
    }
}
