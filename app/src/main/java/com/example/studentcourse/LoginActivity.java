package com.example.studentcourse;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.Toast;
import android.app.Activity;

/**
 * 登录界面，应用入口Activity
 * 负责用户登录验证和会话管理
 */
public class LoginActivity extends Activity {

    private UserSession userSession;
    private DatabaseInitializer databaseInitializer;
    private EditText etUserId;
    private RadioGroup rgRole;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        userSession = new UserSession(this);
        databaseInitializer = new DatabaseInitializer(this);

        // 初始化示例数据（仅在数据库为空时执行）
        databaseInitializer.initializeSampleData();

        // 如果已有登录状态，直接跳转到主界面
        if (userSession.isLoggedIn()) {
            navigateToMain();
            return;
        }

        etUserId = findViewById(R.id.et_user_id);
        rgRole = findViewById(R.id.rg_role);
        Button btnLogin = findViewById(R.id.btn_login);

        btnLogin.setOnClickListener(v -> login());
    }

    /**
     * 处理用户登录逻辑
     * 验证输入并根据角色验证账号是否存在
     */
    private void login() {
        String userId = etUserId.getText().toString().trim();

        if (TextUtils.isEmpty(userId)) {
            Toast.makeText(this, "请输入学号/工号", Toast.LENGTH_SHORT).show();
            return;
        }

        // 获取用户选择的角色
        int selectedRoleId = rgRole.getCheckedRadioButtonId();
        UserRole role = selectedRoleId == R.id.rb_student ? UserRole.STUDENT : UserRole.TEACHER;

        // 学生角色需要验证学号是否存在，教师角色不验证
        if (role == UserRole.STUDENT) {
            StudentDAO studentDAO = new StudentDAO(this);
            Student student = studentDAO.getStudent(userId);
            if (student == null) {
                Toast.makeText(this, "学号不存在，请先联系管理员添加学生信息", Toast.LENGTH_LONG).show();
                return;
            }
        }

        // 保存登录状态
        userSession.saveSession(userId, role);

        Toast.makeText(this, "登录成功", Toast.LENGTH_SHORT).show();
        navigateToMain();
    }

    /**
     * 根据用户角色跳转到对应的主界面
     */
    private void navigateToMain() {
        Intent intent;
        if (userSession.getUserRole() == UserRole.STUDENT) {
            intent = new Intent(LoginActivity.this, StudentDashboardActivity.class);
        } else {
            intent = new Intent(LoginActivity.this, TeacherDashboardActivity.class);
        }
        startActivity(intent);
        finish(); // 关闭登录界面，防止返回键回到此页面
    }
}
