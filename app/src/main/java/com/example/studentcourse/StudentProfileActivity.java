package com.example.studentcourse;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.Toast;
import android.app.Activity;

public class StudentProfileActivity extends Activity {

    private UserSession userSession;
    private StudentDAO studentDAO;
    private EditText etStudentId, etStudentName, etStudentAge, etStudentPhone;
    private RadioGroup rgGender;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_student_profile);

        userSession = new UserSession(this);
        studentDAO = new StudentDAO(this);

        etStudentId = findViewById(R.id.et_student_id);
        etStudentName = findViewById(R.id.et_student_name);
        etStudentAge = findViewById(R.id.et_student_age);
        etStudentPhone = findViewById(R.id.et_student_phone);
        rgGender = findViewById(R.id.rg_gender);
        Button btnSaveProfile = findViewById(R.id.btn_save_profile);

        loadStudentInfo();

        btnSaveProfile.setOnClickListener(v -> saveProfile());
    }

    private void loadStudentInfo() {
        String studentId = userSession.getUserId();
        Student student = studentDAO.getStudent(studentId);

        if (student != null) {
            etStudentId.setText(student.getStudentId());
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

    private void saveProfile() {
        String name = etStudentName.getText().toString().trim();
        String ageStr = etStudentAge.getText().toString().trim();
        String phone = etStudentPhone.getText().toString().trim();
        int selectedGenderId = rgGender.getCheckedRadioButtonId();
        String gender = selectedGenderId == R.id.rb_male ? "男" : "女";

        if (TextUtils.isEmpty(name) || TextUtils.isEmpty(ageStr)) {
            Toast.makeText(this, "请填写完整信息", Toast.LENGTH_SHORT).show();
            return;
        }

        int age = Integer.parseInt(ageStr);
        String studentId = userSession.getUserId();
        Student student = new Student(studentId, name, gender, age, phone);

        boolean success = studentDAO.updateStudent(student);
        if (success) {
            Toast.makeText(this, "更新成功", Toast.LENGTH_SHORT).show();
            finish();
        } else {
            Toast.makeText(this, "更新失败", Toast.LENGTH_SHORT).show();
        }
    }
}
