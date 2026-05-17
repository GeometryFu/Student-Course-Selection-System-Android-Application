package com.example.studentcourse;

import android.content.Context;
import android.content.SharedPreferences;

/**
 * 用户会话管理类，使用SharedPreferences存储登录状态
 */
public class UserSession {
    private static final String PREF_NAME = "UserSession";
    private static final String KEY_USER_ID = "user_id";
    private static final String KEY_USER_ROLE = "user_role";

    private SharedPreferences sharedPreferences;

    public UserSession(Context context) {
        sharedPreferences = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
    }

    /**
     * 保存用户登录状态到SharedPreferences
     * @param userId 用户ID（学号/工号）
     * @param role 用户角色（学生/教师）
     */
    public void saveSession(String userId, UserRole role) {
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putString(KEY_USER_ID, userId);
        editor.putString(KEY_USER_ROLE, role.name());
        editor.apply(); // apply()异步写入，性能优于commit()
    }

    /**
     * 获取当前登录用户的ID
     */
    public String getUserId() {
        return sharedPreferences.getString(KEY_USER_ID, null);
    }

    /**
     * 获取当前登录用户的角色
     */
    public UserRole getUserRole() {
        String role = sharedPreferences.getString(KEY_USER_ROLE, null);
        return role != null ? UserRole.valueOf(role) : null;
    }

    /**
     * 检查用户是否已登录
     */
    public boolean isLoggedIn() {
        return getUserId() != null && getUserRole() != null;
    }

    /**
     * 清除用户登录状态，用于退出登录
     */
    public void clearSession() {
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.clear();
        editor.apply();
    }
}
