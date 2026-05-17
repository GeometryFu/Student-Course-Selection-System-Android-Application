package com.example.studentcourse;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.Toast;
import android.app.Activity;

public class StudentEditActivity extends Activity {

    private StudentDAO studentDAO;
    private EditText etStudentId, etStudentName, etStudentAge, etStudentPhone;
    private RadioGroup rgGender;
    private String editStudentId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_student_edit);

        studentDAO = new StudentDAO(this);
        etStudentId = findViewById(R.id.et_student_id);
        etStudentName = findViewById(R.id.et_student_name);
        etStudentAge = findViewById(R.id.et_student_age);
        etStudentPhone = findViewById(R.id.et_student_phone);
        rgGender = findViewById(R.id.rg_gender);
        Button btnSaveStudent = findViewById(R.id.btn_save_student);

        editStudentId = getIntent().getStringExtra("student_id");

        if (editStudentId != null) {
            setTitle("编辑学生");
            loadStudentInfo();
        } else {
            setTitle("添加学生");
        }

        btnSaveStudent.setOnClickListener(v -> saveStudent());
    }

    private void loadStudentInfo() {
        Student student = studentDAO.getStudent(editStudentId);
        if (student != null) {
            etStudentId.setText(student.getStudentId());
            etStudentId.setEnabled(false);
            etStudentName.setText(student.getName());
            etStudentAge.setText(String.valueOf(student.getAge()));
            etStudentPhone.setText(student.getPhone());

            if ("男".equals(student.getGender())) {
                rgGender.check(R.id.rb_male);
            } else {
                rgGender.check(R.id.rb_female);
            }
        }
    }

    private void saveStudent() {
        String studentId = etStudentId.getText().toString().trim();
        String name = etStudentName.getText().toString().trim();
        String ageStr = etStudentAge.getText().toString().trim();
        String phone = etStudentPhone.getText().toString().trim();
        int selectedGenderId = rgGender.getCheckedRadioButtonId();
        String gender = selectedGenderId == R.id.rb_male ? "男" : "女";

        if (TextUtils.isEmpty(studentId) || TextUtils.isEmpty(name) || TextUtils.isEmpty(ageStr)) {
            Toast.makeText(this, "请填写完整信息", Toast.LENGTH_SHORT).show();
            return;
        }

        int age = Integer.parseInt(ageStr);
        Student student = new Student(studentId, name, gender, age, phone);

        boolean success;
        if (editStudentId != null) {
            success = studentDAO.updateStudent(student);
        } else {
            success = studentDAO.addStudent(student);
        }

        if (success) {
            Toast.makeText(this, editStudentId != null ? "更新成功" : "添加成功", Toast.LENGTH_SHORT).show();
            finish();
        } else {
            Toast.makeText(this, editStudentId != null ? "更新失败" : "添加失败（学号可能已存在）", Toast.LENGTH_SHORT).show();
        }
    }
}
