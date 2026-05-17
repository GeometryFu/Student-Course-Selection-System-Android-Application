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

public class CourseManageActivity extends Activity {

    private CourseDAO courseDAO;
    private List<Course> courses;
    private ListView lvCourses;
    private ArrayAdapter<String> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_course_manage);

        courseDAO = new CourseDAO(this);
        lvCourses = findViewById(R.id.lv_courses);
        Button btnAddCourse = findViewById(R.id.btn_add_course);

        loadCourses();

        btnAddCourse.setOnClickListener(v -> {
            Intent intent = new Intent(CourseManageActivity.this, CourseEditActivity.class);
            startActivity(intent);
        });

        lvCourses.setOnItemClickListener((parent, view, position, id) -> {
            Course course = courses.get(position);
            showCourseDialog(course);
        });
    }

    private void loadCourses() {
        courses = courseDAO.getAllCourses();
        String[] courseItems = new String[courses.size()];
        for (int i = 0; i < courses.size(); i++) {
            Course c = courses.get(i);
            courseItems[i] = c.getCourseId() + " - " + c.getCourseName() + " - " + c.getCredits() + "学分";
        }
        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, courseItems);
        lvCourses.setAdapter(adapter);
    }

    private void showCourseDialog(Course course) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("课程信息")
                .setMessage("课程号: " + course.getCourseId() + "\n" +
                        "课程名称: " + course.getCourseName() + "\n" +
                        "学分: " + course.getCredits())
                .setPositiveButton("编辑", (dialog, which) -> {
                    Intent intent = new Intent(CourseManageActivity.this, CourseEditActivity.class);
                    intent.putExtra("course_id", course.getCourseId());
                    startActivity(intent);
                })
                .setNegativeButton("删除", (dialog, which) -> {
                    confirmDelete(course);
                })
                .setNeutralButton("取消", null)
                .show();
    }

    private void confirmDelete(Course course) {
        new AlertDialog.Builder(this)
                .setTitle("确认删除")
                .setMessage("确定要删除课程 " + course.getCourseName() + " 吗？\n该课程的选课记录也将被删除。")
                .setPositiveButton("删除", (dialog, which) -> {
                    boolean success = courseDAO.deleteCourse(course.getCourseId());
                    if (success) {
                        Toast.makeText(this, "删除成功", Toast.LENGTH_SHORT).show();
                        loadCourses();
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
        loadCourses();
    }
}
