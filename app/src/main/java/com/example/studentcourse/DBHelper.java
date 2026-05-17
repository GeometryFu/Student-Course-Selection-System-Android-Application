package com.example.studentcourse;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

/**
 * 数据库辅助类，负责数据库的创建、版本管理和表结构定义
 */
public class DBHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "student_course.db";
    private static final int DATABASE_VERSION = 1;

    // 学生表名及列名定义
    public static final String TABLE_STUDENT = "students";
    public static final String COLUMN_STUDENT_ID = "student_id";
    public static final String COLUMN_STUDENT_NAME = "name";
    public static final String COLUMN_STUDENT_GENDER = "gender";
    public static final String COLUMN_STUDENT_AGE = "age";
    public static final String COLUMN_STUDENT_PHONE = "phone";

    // 课程表名及列名定义
    public static final String TABLE_COURSE = "courses";
    public static final String COLUMN_COURSE_ID = "course_id";
    public static final String COLUMN_COURSE_NAME = "course_name";
    public static final String COLUMN_COURSE_CREDITS = "credits";

    // 选课表名及列名定义
    public static final String TABLE_ENROLLMENT = "enrollments";
    public static final String COLUMN_ENROLLMENT_STUDENT_ID = "student_id";
    public static final String COLUMN_ENROLLMENT_COURSE_ID = "course_id";
    public static final String COLUMN_ENROLLMENT_GRADE = "grade";

    // 创建学生表的SQL语句，学号作为主键
    private static final String CREATE_TABLE_STUDENT = "CREATE TABLE " + TABLE_STUDENT + "("
            + COLUMN_STUDENT_ID + " TEXT PRIMARY KEY, "
            + COLUMN_STUDENT_NAME + " TEXT NOT NULL, "
            + COLUMN_STUDENT_GENDER + " TEXT, "
            + COLUMN_STUDENT_AGE + " INTEGER, "
            + COLUMN_STUDENT_PHONE + " TEXT)";

    // 创建课程表的SQL语句，课程号作为主键
    private static final String CREATE_TABLE_COURSE = "CREATE TABLE " + TABLE_COURSE + "("
            + COLUMN_COURSE_ID + " TEXT PRIMARY KEY, "
            + COLUMN_COURSE_NAME + " TEXT NOT NULL, "
            + COLUMN_COURSE_CREDITS + " REAL)";

    // 创建选课表的SQL语句，使用联合主键和外键约束保证参照完整性
    private static final String CREATE_TABLE_ENROLLMENT = "CREATE TABLE " + TABLE_ENROLLMENT + "("
            + COLUMN_ENROLLMENT_STUDENT_ID + " TEXT, "
            + COLUMN_ENROLLMENT_COURSE_ID + " TEXT, "
            + COLUMN_ENROLLMENT_GRADE + " REAL DEFAULT -1, "
            + "PRIMARY KEY (" + COLUMN_ENROLLMENT_STUDENT_ID + ", " + COLUMN_ENROLLMENT_COURSE_ID + "), "
            + "FOREIGN KEY (" + COLUMN_ENROLLMENT_STUDENT_ID + ") REFERENCES " + TABLE_STUDENT + "(" + COLUMN_STUDENT_ID + "), "
            + "FOREIGN KEY (" + COLUMN_ENROLLMENT_COURSE_ID + ") REFERENCES " + TABLE_COURSE + "(" + COLUMN_COURSE_ID + "))";

    public DBHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    /**
     * 数据库首次创建时调用，执行建表语句
     */
    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(CREATE_TABLE_STUDENT);
        db.execSQL(CREATE_TABLE_COURSE);
        db.execSQL(CREATE_TABLE_ENROLLMENT);
    }

    /**
     * 数据库版本升级时调用，先删除旧表再重新创建
     */
    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_ENROLLMENT);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_COURSE);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_STUDENT);
        onCreate(db);
    }
}
