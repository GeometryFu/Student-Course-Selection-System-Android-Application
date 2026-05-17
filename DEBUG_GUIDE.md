# 调试指南 - 闪退问题

## 问题描述
登录后点击"我的课程"、"选课"等按钮时应用闪退。

## 已添加的错误处理

我已经在 `StudentMyCoursesActivity` 中添加了详细的错误处理和日志记录。现在需要查看logcat输出来确定具体错误。

## 调试步骤

### 方法1：使用Android Studio查看logcat

1. 在Android Studio中打开 Logcat 窗口（View → Tool Windows → Logcat）
2. 运行应用并登录
3. 点击"我的课程"按钮
4. 在Logcat中搜索 `StudentMyCourses` 或 `Error`
5. 查看错误信息

### 方法2：使用adb查看日志

```bash
adb logcat | findstr "StudentMyCourses"
```

### 方法3：检查数据库是否正确初始化

在adb shell中查看数据库：

```bash
adb shell
cd /data/data/com.example.studentcourse/databases
ls -la
```

## 可能的原因

### 1. 数据库未正确初始化
**症状：** 查询时出现空指针异常或表不存在

**解决方案：** 
- 清除应用数据后重新运行
- 在设置 → 应用 → 学生选课系统 → 存储 → 清除数据

### 2. 用户会话问题
**症状：** getUserId() 返回 null

**解决方案：**
- 重新登录
- 检查是否正确保存了会话

### 3. 布局文件引用错误
**症状：** findViewById 返回 null

**解决方案：**
- 检查布局文件中的ID是否正确
- 检查是否使用了正确的布局文件

## 临时解决方案

如果问题持续，可以尝试以下操作：

1. **清除应用数据**
   - 设置 → 应用 → 学生选课系统 → 存储 → 清除数据
   
2. **重新安装应用**
   ```bash
   adb uninstall com.example.studentcourse
   # 然后重新安装
   adb install app/build/outputs/apk/debug/app-debug.apk
   ```

3. **检查数据库文件**
   ```bash
   adb shell
   run-as com.example.studentcourse
   ls databases/
   ```

## 下一步

请运行应用并查看logcat输出，告诉我具体的错误信息，我会根据错误日志进一步修复问题。

常见的错误类型：
- NullPointerException → 某个对象为null
- SQLiteException → 数据库表不存在
- IllegalStateException → Activity生命周期问题
- Resources$NotFoundException → 资源文件找不到
