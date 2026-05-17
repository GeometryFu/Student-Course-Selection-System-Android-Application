package com.example.studentcourse;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.Toast;
import android.app.Activity;
import android.app.AlertDialog;
import java.util.List;

public class StudentManageActivity extends Activity {

    private StudentDAO studentDAO;
    private List<Student> students;
    private ListView lvStudents;
    private ArrayAdapter<String> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_student_manage);

        studentDAO = new StudentDAO(this);
        lvStudents = findViewById(R.id.lv_students);
        Button btnAddStudent = findViewById(R.id.btn_add_student);

        loadStudents();

        btnAddStudent.setOnClickListener(v -> {
            Intent intent = new Intent(StudentManageActivity.this, StudentEditActivity.class);
            startActivity(intent);
        });

        lvStudents.setOnItemClickListener((parent, view, position, id) -> {
            Student student = students.get(position);
            showStudentDialog(student);
        });
    }

    private void loadStudents() {
        students = studentDAO.getAllStudents();
        String[] studentItems = new String[students.size()];
        for (int i = 0; i < students.size(); i++) {
            Student s = students.get(i);
            studentItems[i] = s.getStudentId() + " - " + s.getName() + " - " +
                    s.getGender() + " - " + s.getAge() + "岁 - " + s.getPhone();
        }
        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, studentItems);
        lvStudents.setAdapter(adapter);
    }

    private void showStudentDialog(Student student) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("学生信息")
                .setMessage("学号: " + student.getStudentId() + "\n" +
                        "姓名: " + student.getName() + "\n" +
                        "性别: " + student.getGender() + "\n" +
                        "年龄: " + student.getAge() + "\n" +
                        "电话: " + student.getPhone())
                .setPositiveButton("编辑", (dialog, which) -> {
                    Intent intent = new Intent(StudentManageActivity.this, StudentEditActivity.class);
                    intent.putExtra("student_id", student.getStudentId());
                    startActivity(intent);
                })
                .setNegativeButton("删除", (dialog, which) -> {
                    confirmDelete(student);
                })
                .setNeutralButton("取消", null)
                .show();
    }

    private void confirmDelete(Student student) {
        new AlertDialog.Builder(this)
                .setTitle("确认删除")
                .setMessage("确定要删除学生 " + student.getName() + " 吗？\n该学生的选课记录也将被删除。")
                .setPositiveButton("删除", (dialog, which) -> {
                    boolean success = studentDAO.deleteStudent(student.getStudentId());
                    if (success) {
                        Toast.makeText(this, "删除成功", Toast.LENGTH_SHORT).show();
                        loadStudents();
                    } else {
                        Toast.makeText(this, "删除失败", Toast.LENGTH_SHORT).show();
                    }
                })
                .setNegativeButton("取消", null)
                .show();
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadStudents();
    }
}
