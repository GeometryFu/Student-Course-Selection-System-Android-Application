package com.example.studentcourse;

import android.app.AlertDialog;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Spinner;
import android.widget.Toast;
import android.app.Activity;
import java.util.List;

public class EnrollmentManageActivity extends Activity {

    private StudentDAO studentDAO;
    private CourseDAO courseDAO;
    private EnrollmentDAO enrollmentDAO;
    private Spinner spinnerStudents, spinnerCourses;
    private ListView lvEnrollments;
    private List<Student> students;
    private List<Course> courses;
    private ArrayAdapter<String> studentAdapter, courseAdapter, enrollmentAdapter;
    private List<EnrollmentDAO.GradeInfo> gradeInfos;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_enrollment_manage);

        studentDAO = new StudentDAO(this);
        courseDAO = new CourseDAO(this);
        enrollmentDAO = new EnrollmentDAO(this);

        spinnerStudents = findViewById(R.id.spinner_students);
        spinnerCourses = findViewById(R.id.spinner_courses);
        lvEnrollments = findViewById(R.id.lv_enrollments);
        Button btnEnroll = findViewById(R.id.btn_enroll);

        loadStudents();
        loadCourses();

        btnEnroll.setOnClickListener(v -> enrollCourse());

        spinnerStudents.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                if (students != null && position < students.size()) {
                    loadEnrollments(students.get(position).getStudentId());
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
            }
        });

        lvEnrollments.setOnItemClickListener((parent, view, position, id) -> {
            if (gradeInfos != null && position < gradeInfos.size()) {
                EnrollmentDAO.GradeInfo info = gradeInfos.get(position);
                showGradeDialog(info);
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
    }

    private void loadCourses() {
        courses = courseDAO.getAllCourses();
        String[] courseItems = new String[courses.size()];
        for (int i = 0; i < courses.size(); i++) {
            courseItems[i] = courses.get(i).toString();
        }
        courseAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, courseItems);
        courseAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerCourses.setAdapter(courseAdapter);
    }

    private void loadEnrollments(String studentId) {
        gradeInfos = enrollmentDAO.getGradesByStudentId(studentId);
        String[] items = new String[gradeInfos.size()];
        for (int i = 0; i < gradeInfos.size(); i++) {
            EnrollmentDAO.GradeInfo info = gradeInfos.get(i);
            String gradeStr = info.getGrade() >= 0 ? String.valueOf(info.getGrade()) : "未录入";
            items[i] = info.getCourseName() + " - 成绩: " + gradeStr;
        }
        enrollmentAdapter = new ArrayAdapter<>(this, R.layout.item_enrollment, R.id.tv_enrollment_info, items);
        lvEnrollments.setAdapter(enrollmentAdapter);
    }

    private void enrollCourse() {
        if (students == null || students.isEmpty()) {
            Toast.makeText(this, "请先添加学生", Toast.LENGTH_SHORT).show();
            return;
        }
        if (courses == null || courses.isEmpty()) {
            Toast.makeText(this, "请先添加课程", Toast.LENGTH_SHORT).show();
            return;
        }

        Student selectedStudent = students.get(spinnerStudents.getSelectedItemPosition());
        Course selectedCourse = courses.get(spinnerCourses.getSelectedItemPosition());

        if (enrollmentDAO.isEnrolled(selectedStudent.getStudentId(), selectedCourse.getCourseId())) {
            Toast.makeText(this, "该学生已选修此课程", Toast.LENGTH_SHORT).show();
            return;
        }

        Enrollment enrollment = new Enrollment(selectedStudent.getStudentId(), selectedCourse.getCourseId(), -1);
        boolean success = enrollmentDAO.addEnrollment(enrollment);

        if (success) {
            Toast.makeText(this, "选课成功", Toast.LENGTH_SHORT).show();
            loadEnrollments(selectedStudent.getStudentId());
        } else {
            Toast.makeText(this, "选课失败", Toast.LENGTH_SHORT).show();
        }
    }

    private void showGradeDialog(EnrollmentDAO.GradeInfo info) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("录入成绩 - " + info.getCourseName());

        final EditText input = new EditText(this);
        input.setHint("请输入成绩（-1表示未录入）");
        input.setInputType(android.text.InputType.TYPE_CLASS_NUMBER | android.text.InputType.TYPE_NUMBER_FLAG_DECIMAL);
        if (info.getGrade() >= 0) {
            input.setText(String.valueOf(info.getGrade()));
        }
        builder.setView(input);

        builder.setPositiveButton("保存", (dialog, which) -> {
            String gradeStr = input.getText().toString().trim();
            if (TextUtils.isEmpty(gradeStr)) {
                Toast.makeText(this, "请输入成绩", Toast.LENGTH_SHORT).show();
                return;
            }
            float grade = Float.parseFloat(gradeStr);
            if (grade < 0 || grade > 100) {
                Toast.makeText(this, "成绩必须在0-100之间", Toast.LENGTH_SHORT).show();
                return;
            }

            Student student = students.get(spinnerStudents.getSelectedItemPosition());
            boolean success = enrollmentDAO.updateGrade(student.getStudentId(), info.getCourseId(), grade);
            if (success) {
                Toast.makeText(this, "成绩保存成功", Toast.LENGTH_SHORT).show();
                loadEnrollments(student.getStudentId());
            } else {
                Toast.makeText(this, "成绩保存失败", Toast.LENGTH_SHORT).show();
            }
        });

        builder.setNegativeButton("删除选课", (dialog, which) -> {
            Student student = students.get(spinnerStudents.getSelectedItemPosition());
            boolean success = enrollmentDAO.deleteEnrollment(student.getStudentId(), info.getCourseId());
            if (success) {
                Toast.makeText(this, "删除成功", Toast.LENGTH_SHORT).show();
                loadEnrollments(student.getStudentId());
            } else {
                Toast.makeText(this, "删除失败", Toast.LENGTH_SHORT).show();
            }
        });

        builder.setNeutralButton("取消", null);
        builder.show();
    }
}
