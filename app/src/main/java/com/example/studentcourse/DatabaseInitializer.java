package com.example.studentcourse;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;

/**
 * 数据库初始化工具类，负责在系统首次运行时插入示例数据
 */
public class DatabaseInitializer {
    private DBHelper dbHelper;

    public DatabaseInitializer(Context context) {
        this.dbHelper = new DBHelper(context);
    }

    /**
     * 初始化示例数据，包括学生、课程和选课记录
     * 仅在数据库为空时执行，避免重复插入
     */
    public void initializeSampleData() {
        SQLiteDatabase db = dbHelper.getWritableDatabase();

        // 检查是否已经有数据，避免重复插入
        if (hasData(db)) {
            return;
        }

        // 依次插入示例学生、课程和选课记录
        insertSampleStudents(db);
        insertSampleCourses(db);
        insertSampleEnrollments(db);

        db.close();
    }

    /**
     * 检查学生表中是否已有数据
     */
    private boolean hasData(SQLiteDatabase db) {
        android.database.Cursor cursor = db.rawQuery("SELECT COUNT(*) FROM " + DBHelper.TABLE_STUDENT, null);
        boolean hasData = false;
        if (cursor.moveToFirst()) {
            hasData = cursor.getInt(0) > 0;
        }
        cursor.close();
        return hasData;
    }

    private void insertSampleStudents(SQLiteDatabase db) {
        android.content.ContentValues[] students = new android.content.ContentValues[5];

        students[0] = new android.content.ContentValues();
        students[0].put(DBHelper.COLUMN_STUDENT_ID, "2021001");
        students[0].put(DBHelper.COLUMN_STUDENT_NAME, "张三");
        students[0].put(DBHelper.COLUMN_STUDENT_GENDER, "男");
        students[0].put(DBHelper.COLUMN_STUDENT_AGE, 20);
        students[0].put(DBHelper.COLUMN_STUDENT_PHONE, "13800138001");

        students[1] = new android.content.ContentValues();
        students[1].put(DBHelper.COLUMN_STUDENT_ID, "2021002");
        students[1].put(DBHelper.COLUMN_STUDENT_NAME, "李四");
        students[1].put(DBHelper.COLUMN_STUDENT_GENDER, "女");
        students[1].put(DBHelper.COLUMN_STUDENT_AGE, 19);
        students[1].put(DBHelper.COLUMN_STUDENT_PHONE, "13800138002");

        students[2] = new android.content.ContentValues();
        students[2].put(DBHelper.COLUMN_STUDENT_ID, "2021003");
        students[2].put(DBHelper.COLUMN_STUDENT_NAME, "王五");
        students[2].put(DBHelper.COLUMN_STUDENT_GENDER, "男");
        students[2].put(DBHelper.COLUMN_STUDENT_AGE, 21);
        students[2].put(DBHelper.COLUMN_STUDENT_PHONE, "13800138003");

        students[3] = new android.content.ContentValues();
        students[3].put(DBHelper.COLUMN_STUDENT_ID, "2021004");
        students[3].put(DBHelper.COLUMN_STUDENT_NAME, "赵六");
        students[3].put(DBHelper.COLUMN_STUDENT_GENDER, "女");
        students[3].put(DBHelper.COLUMN_STUDENT_AGE, 20);
        students[3].put(DBHelper.COLUMN_STUDENT_PHONE, "13800138004");

        students[4] = new android.content.ContentValues();
        students[4].put(DBHelper.COLUMN_STUDENT_ID, "2021005");
        students[4].put(DBHelper.COLUMN_STUDENT_NAME, "孙七");
        students[4].put(DBHelper.COLUMN_STUDENT_GENDER, "男");
        students[4].put(DBHelper.COLUMN_STUDENT_AGE, 22);
        students[4].put(DBHelper.COLUMN_STUDENT_PHONE, "13800138005");

        for (android.content.ContentValues cv : students) {
            db.insert(DBHelper.TABLE_STUDENT, null, cv);
        }
    }

    private void insertSampleCourses(SQLiteDatabase db) {
        android.content.ContentValues[] courses = new android.content.ContentValues[6];

        courses[0] = new android.content.ContentValues();
        courses[0].put(DBHelper.COLUMN_COURSE_ID, "CS101");
        courses[0].put(DBHelper.COLUMN_COURSE_NAME, "计算机基础");
        courses[0].put(DBHelper.COLUMN_COURSE_CREDITS, 3.0f);

        courses[1] = new android.content.ContentValues();
        courses[1].put(DBHelper.COLUMN_COURSE_ID, "CS201");
        courses[1].put(DBHelper.COLUMN_COURSE_NAME, "数据结构");
        courses[1].put(DBHelper.COLUMN_COURSE_CREDITS, 4.0f);

        courses[2] = new android.content.ContentValues();
        courses[2].put(DBHelper.COLUMN_COURSE_ID, "CS301");
        courses[2].put(DBHelper.COLUMN_COURSE_NAME, "操作系统");
        courses[2].put(DBHelper.COLUMN_COURSE_CREDITS, 3.5f);

        courses[3] = new android.content.ContentValues();
        courses[3].put(DBHelper.COLUMN_COURSE_ID, "MATH101");
        courses[3].put(DBHelper.COLUMN_COURSE_NAME, "高等数学");
        courses[3].put(DBHelper.COLUMN_COURSE_CREDITS, 5.0f);

        courses[4] = new android.content.ContentValues();
        courses[4].put(DBHelper.COLUMN_COURSE_ID, "MATH201");
        courses[4].put(DBHelper.COLUMN_COURSE_NAME, "线性代数");
        courses[4].put(DBHelper.COLUMN_COURSE_CREDITS, 3.0f);

        courses[5] = new android.content.ContentValues();
        courses[5].put(DBHelper.COLUMN_COURSE_ID, "ENG101");
        courses[5].put(DBHelper.COLUMN_COURSE_NAME, "大学英语");
        courses[5].put(DBHelper.COLUMN_COURSE_CREDITS, 4.0f);

        for (android.content.ContentValues cv : courses) {
            db.insert(DBHelper.TABLE_COURSE, null, cv);
        }
    }

    private void insertSampleEnrollments(SQLiteDatabase db) {
        android.content.ContentValues[] enrollments = new android.content.ContentValues[8];

        enrollments[0] = new android.content.ContentValues();
        enrollments[0].put(DBHelper.COLUMN_ENROLLMENT_STUDENT_ID, "2021001");
        enrollments[0].put(DBHelper.COLUMN_ENROLLMENT_COURSE_ID, "CS101");
        enrollments[0].put(DBHelper.COLUMN_ENROLLMENT_GRADE, 85.0f);

        enrollments[1] = new android.content.ContentValues();
        enrollments[1].put(DBHelper.COLUMN_ENROLLMENT_STUDENT_ID, "2021001");
        enrollments[1].put(DBHelper.COLUMN_ENROLLMENT_COURSE_ID, "CS201");
        enrollments[1].put(DBHelper.COLUMN_ENROLLMENT_GRADE, 92.0f);

        enrollments[2] = new android.content.ContentValues();
        enrollments[2].put(DBHelper.COLUMN_ENROLLMENT_STUDENT_ID, "2021001");
        enrollments[2].put(DBHelper.COLUMN_ENROLLMENT_COURSE_ID, "MATH101");
        enrollments[2].put(DBHelper.COLUMN_ENROLLMENT_GRADE, 78.0f);

        enrollments[3] = new android.content.ContentValues();
        enrollments[3].put(DBHelper.COLUMN_ENROLLMENT_STUDENT_ID, "2021002");
        enrollments[3].put(DBHelper.COLUMN_ENROLLMENT_COURSE_ID, "CS101");
        enrollments[3].put(DBHelper.COLUMN_ENROLLMENT_GRADE, 90.0f);

        enrollments[4] = new android.content.ContentValues();
        enrollments[4].put(DBHelper.COLUMN_ENROLLMENT_STUDENT_ID, "2021002");
        enrollments[4].put(DBHelper.COLUMN_ENROLLMENT_COURSE_ID, "CS301");
        enrollments[4].put(DBHelper.COLUMN_ENROLLMENT_GRADE, 88.0f);

        enrollments[5] = new android.content.ContentValues();
        enrollments[5].put(DBHelper.COLUMN_ENROLLMENT_STUDENT_ID, "2021003");
        enrollments[5].put(DBHelper.COLUMN_ENROLLMENT_COURSE_ID, "CS201");
        enrollments[5].put(DBHelper.COLUMN_ENROLLMENT_GRADE, 95.0f);

        enrollments[6] = new android.content.ContentValues();
        enrollments[6].put(DBHelper.COLUMN_ENROLLMENT_STUDENT_ID, "2021003");
        enrollments[6].put(DBHelper.COLUMN_ENROLLMENT_COURSE_ID, "MATH201");
        enrollments[6].put(DBHelper.COLUMN_ENROLLMENT_GRADE, 82.0f);

        enrollments[7] = new android.content.ContentValues();
        enrollments[7].put(DBHelper.COLUMN_ENROLLMENT_STUDENT_ID, "2021004");
        enrollments[7].put(DBHelper.COLUMN_ENROLLMENT_COURSE_ID, "ENG101");
        enrollments[7].put(DBHelper.COLUMN_ENROLLMENT_GRADE, 91.0f);

        for (android.content.ContentValues cv : enrollments) {
            db.insert(DBHelper.TABLE_ENROLLMENT, null, cv);
        }
    }
}
