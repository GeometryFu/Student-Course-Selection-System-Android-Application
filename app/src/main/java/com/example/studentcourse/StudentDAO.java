package com.example.studentcourse;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import java.util.ArrayList;
import java.util.List;

public class StudentDAO {
    private DBHelper dbHelper;

    public StudentDAO(Context context) {
        this.dbHelper = new DBHelper(context);
    }

    /**
     * 添加学生信息到数据库
     * @param student 学生对象，包含学号、姓名、性别、年龄、电话等信息
     * @return 添加成功返回true，失败返回false（如学号已存在）
     */
    public boolean addStudent(Student student) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        // 将学生对象的属性映射到数据库字段
        values.put(DBHelper.COLUMN_STUDENT_ID, student.getStudentId());
        values.put(DBHelper.COLUMN_STUDENT_NAME, student.getName());
        values.put(DBHelper.COLUMN_STUDENT_GENDER, student.getGender());
        values.put(DBHelper.COLUMN_STUDENT_AGE, student.getAge());
        values.put(DBHelper.COLUMN_STUDENT_PHONE, student.getPhone());

        // 执行插入操作，返回插入行号，-1表示插入失败
        long result = db.insert(DBHelper.TABLE_STUDENT, null, values);
        return result != -1;
    }

    public boolean updateStudent(Student student) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(DBHelper.COLUMN_STUDENT_NAME, student.getName());
        values.put(DBHelper.COLUMN_STUDENT_GENDER, student.getGender());
        values.put(DBHelper.COLUMN_STUDENT_AGE, student.getAge());
        values.put(DBHelper.COLUMN_STUDENT_PHONE, student.getPhone());

        int result = db.update(DBHelper.TABLE_STUDENT, values,
                DBHelper.COLUMN_STUDENT_ID + "=?",
                new String[]{student.getStudentId()});
        return result > 0;
    }

    public boolean deleteStudent(String studentId) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        db.delete(DBHelper.TABLE_ENROLLMENT,
                DBHelper.COLUMN_ENROLLMENT_STUDENT_ID + "=?",
                new String[]{studentId});
        int result = db.delete(DBHelper.TABLE_STUDENT,
                DBHelper.COLUMN_STUDENT_ID + "=?",
                new String[]{studentId});
        return result > 0;
    }

    public Student getStudent(String studentId) {
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = db.query(DBHelper.TABLE_STUDENT, null,
                DBHelper.COLUMN_STUDENT_ID + "=?",
                new String[]{studentId}, null, null, null);

        Student student = null;
        if (cursor.moveToFirst()) {
            student = cursorToStudent(cursor);
        }
        cursor.close();
        return student;
    }

    public List<Student> getAllStudents() {
        List<Student> students = new ArrayList<>();
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = db.query(DBHelper.TABLE_STUDENT, null, null, null, null, null, null);

        if (cursor.moveToFirst()) {
            do {
                students.add(cursorToStudent(cursor));
            } while (cursor.moveToNext());
        }
        cursor.close();
        return students;
    }

    public List<Student> searchStudents(String keyword) {
        List<Student> students = new ArrayList<>();
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        String selection = DBHelper.COLUMN_STUDENT_ID + " LIKE ? OR " +
                DBHelper.COLUMN_STUDENT_NAME + " LIKE ?";
        String[] selectionArgs = new String[]{"%" + keyword + "%", "%" + keyword + "%"};

        Cursor cursor = db.query(DBHelper.TABLE_STUDENT, null, selection, selectionArgs, null, null, null);

        if (cursor.moveToFirst()) {
            do {
                students.add(cursorToStudent(cursor));
            } while (cursor.moveToNext());
        }
        cursor.close();
        return students;
    }

    private Student cursorToStudent(Cursor cursor) {
        return new Student(
                cursor.getString(cursor.getColumnIndexOrThrow(DBHelper.COLUMN_STUDENT_ID)),
                cursor.getString(cursor.getColumnIndexOrThrow(DBHelper.COLUMN_STUDENT_NAME)),
                cursor.getString(cursor.getColumnIndexOrThrow(DBHelper.COLUMN_STUDENT_GENDER)),
                cursor.getInt(cursor.getColumnIndexOrThrow(DBHelper.COLUMN_STUDENT_AGE)),
                cursor.getString(cursor.getColumnIndexOrThrow(DBHelper.COLUMN_STUDENT_PHONE))
        );
    }
}
