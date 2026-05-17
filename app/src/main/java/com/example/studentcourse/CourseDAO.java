package com.example.studentcourse;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import java.util.ArrayList;
import java.util.List;

public class CourseDAO {
    private DBHelper dbHelper;

    public CourseDAO(Context context) {
        this.dbHelper = new DBHelper(context);
    }

    public boolean addCourse(Course course) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(DBHelper.COLUMN_COURSE_ID, course.getCourseId());
        values.put(DBHelper.COLUMN_COURSE_NAME, course.getCourseName());
        values.put(DBHelper.COLUMN_COURSE_CREDITS, course.getCredits());

        long result = db.insert(DBHelper.TABLE_COURSE, null, values);
        return result != -1;
    }

    public boolean updateCourse(Course course) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(DBHelper.COLUMN_COURSE_NAME, course.getCourseName());
        values.put(DBHelper.COLUMN_COURSE_CREDITS, course.getCredits());

        int result = db.update(DBHelper.TABLE_COURSE, values,
                DBHelper.COLUMN_COURSE_ID + "=?",
                new String[]{course.getCourseId()});
        return result > 0;
    }

    public boolean deleteCourse(String courseId) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        db.delete(DBHelper.TABLE_ENROLLMENT,
                DBHelper.COLUMN_ENROLLMENT_COURSE_ID + "=?",
                new String[]{courseId});
        int result = db.delete(DBHelper.TABLE_COURSE,
                DBHelper.COLUMN_COURSE_ID + "=?",
                new String[]{courseId});
        return result > 0;
    }

    public Course getCourse(String courseId) {
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = db.query(DBHelper.TABLE_COURSE, null,
                DBHelper.COLUMN_COURSE_ID + "=?",
                new String[]{courseId}, null, null, null);

        Course course = null;
        if (cursor.moveToFirst()) {
            course = cursorToCourse(cursor);
        }
        cursor.close();
        return course;
    }

    public List<Course> getAllCourses() {
        List<Course> courses = new ArrayList<>();
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = db.query(DBHelper.TABLE_COURSE, null, null, null, null, null, null);

        if (cursor.moveToFirst()) {
            do {
                courses.add(cursorToCourse(cursor));
            } while (cursor.moveToNext());
        }
        cursor.close();
        return courses;
    }

    public List<Course> searchCourses(String keyword) {
        List<Course> courses = new ArrayList<>();
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        String selection = DBHelper.COLUMN_COURSE_ID + " LIKE ? OR " +
                DBHelper.COLUMN_COURSE_NAME + " LIKE ?";
        String[] selectionArgs = new String[]{"%" + keyword + "%", "%" + keyword + "%"};

        Cursor cursor = db.query(DBHelper.TABLE_COURSE, null, selection, selectionArgs, null, null, null);

        if (cursor.moveToFirst()) {
            do {
                courses.add(cursorToCourse(cursor));
            } while (cursor.moveToNext());
        }
        cursor.close();
        return courses;
    }

    private Course cursorToCourse(Cursor cursor) {
        return new Course(
                cursor.getString(cursor.getColumnIndexOrThrow(DBHelper.COLUMN_COURSE_ID)),
                cursor.getString(cursor.getColumnIndexOrThrow(DBHelper.COLUMN_COURSE_NAME)),
                cursor.getFloat(cursor.getColumnIndexOrThrow(DBHelper.COLUMN_COURSE_CREDITS))
        );
    }
}
