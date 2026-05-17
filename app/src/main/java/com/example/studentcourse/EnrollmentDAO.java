package com.example.studentcourse;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import java.util.ArrayList;
import java.util.List;

/**
 * 选课数据访问类，处理选课关系和成绩的数据库操作
 */
public class EnrollmentDAO {
    private DBHelper dbHelper;

    public EnrollmentDAO(Context context) {
        this.dbHelper = new DBHelper(context);
    }

    /**
     * 添加选课记录
     * @param enrollment 选课对象，包含学生ID、课程号和初始成绩（-1表示未录入）
     */
    public boolean addEnrollment(Enrollment enrollment) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(DBHelper.COLUMN_ENROLLMENT_STUDENT_ID, enrollment.getStudentId());
        values.put(DBHelper.COLUMN_ENROLLMENT_COURSE_ID, enrollment.getCourseId());
        values.put(DBHelper.COLUMN_ENROLLMENT_GRADE, enrollment.getGrade());

        long result = db.insert(DBHelper.TABLE_ENROLLMENT, null, values);
        return result != -1;
    }

    /**
     * 更新学生某门课程的成绩
     */
    public boolean updateGrade(String studentId, String courseId, float grade) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(DBHelper.COLUMN_ENROLLMENT_GRADE, grade);

        int result = db.update(DBHelper.TABLE_ENROLLMENT, values,
                DBHelper.COLUMN_ENROLLMENT_STUDENT_ID + "=? AND " +
                        DBHelper.COLUMN_ENROLLMENT_COURSE_ID + "=?",
                new String[]{studentId, courseId});
        return result > 0;
    }

    /**
     * 删除选课记录（退课）
     */
    public boolean deleteEnrollment(String studentId, String courseId) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        int result = db.delete(DBHelper.TABLE_ENROLLMENT,
                DBHelper.COLUMN_ENROLLMENT_STUDENT_ID + "=? AND " +
                        DBHelper.COLUMN_ENROLLMENT_COURSE_ID + "=?",
                new String[]{studentId, courseId});
        return result > 0;
    }

    /**
     * 查询某个学生选修的所有课程
     * 使用INNER JOIN连接课程表和选课表
     */
    public List<Course> getCoursesByStudentId(String studentId) {
        List<Course> courses = new ArrayList<>();
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        String query = "SELECT c.* FROM " + DBHelper.TABLE_COURSE + " c " +
                "INNER JOIN " + DBHelper.TABLE_ENROLLMENT + " e ON c." + DBHelper.COLUMN_COURSE_ID + " = e." + DBHelper.COLUMN_ENROLLMENT_COURSE_ID + " " +
                "WHERE e." + DBHelper.COLUMN_ENROLLMENT_STUDENT_ID + " = ?";

        Cursor cursor = db.rawQuery(query, new String[]{studentId});

        if (cursor.moveToFirst()) {
            do {
                courses.add(new Course(
                        cursor.getString(cursor.getColumnIndexOrThrow(DBHelper.COLUMN_COURSE_ID)),
                        cursor.getString(cursor.getColumnIndexOrThrow(DBHelper.COLUMN_COURSE_NAME)),
                        cursor.getFloat(cursor.getColumnIndexOrThrow(DBHelper.COLUMN_COURSE_CREDITS))
                ));
            } while (cursor.moveToNext()); // 必须调用moveToNext()移动游标，否则会导致死循环
        }
        cursor.close();
        return courses;
    }

    /**
     * 查询选修某门课程的所有学生
     */
    public List<Student> getStudentsByCourseId(String courseId) {
        List<Student> students = new ArrayList<>();
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        String query = "SELECT s.* FROM " + DBHelper.TABLE_STUDENT + " s " +
                "INNER JOIN " + DBHelper.TABLE_ENROLLMENT + " e ON s." + DBHelper.COLUMN_STUDENT_ID + " = e." + DBHelper.COLUMN_ENROLLMENT_STUDENT_ID + " " +
                "WHERE e." + DBHelper.COLUMN_ENROLLMENT_COURSE_ID + " = ?";

        Cursor cursor = db.rawQuery(query, new String[]{courseId});

        if (cursor.moveToFirst()) {
            do {
                students.add(new Student(
                        cursor.getString(cursor.getColumnIndexOrThrow(DBHelper.COLUMN_STUDENT_ID)),
                        cursor.getString(cursor.getColumnIndexOrThrow(DBHelper.COLUMN_STUDENT_NAME)),
                        cursor.getString(cursor.getColumnIndexOrThrow(DBHelper.COLUMN_STUDENT_GENDER)),
                        cursor.getInt(cursor.getColumnIndexOrThrow(DBHelper.COLUMN_STUDENT_AGE)),
                        cursor.getString(cursor.getColumnIndexOrThrow(DBHelper.COLUMN_STUDENT_PHONE))
                ));
            } while (cursor.moveToNext());
        }
        cursor.close();
        return students;
    }

    public float getGrade(String studentId, String courseId) {
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = db.query(DBHelper.TABLE_ENROLLMENT,
                new String[]{DBHelper.COLUMN_ENROLLMENT_GRADE},
                DBHelper.COLUMN_ENROLLMENT_STUDENT_ID + "=? AND " +
                        DBHelper.COLUMN_ENROLLMENT_COURSE_ID + "=?",
                new String[]{studentId, courseId}, null, null, null);

        float grade = -1;
        if (cursor.moveToFirst()) {
            grade = cursor.getFloat(cursor.getColumnIndexOrThrow(DBHelper.COLUMN_ENROLLMENT_GRADE));
        }
        cursor.close();
        return grade;
    }

    public List<GradeInfo> getGradesByStudentId(String studentId) {
        List<GradeInfo> gradeInfos = new ArrayList<>();
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        String query = "SELECT c." + DBHelper.COLUMN_COURSE_ID + ", c." + DBHelper.COLUMN_COURSE_NAME +
                ", c." + DBHelper.COLUMN_COURSE_CREDITS + ", e." + DBHelper.COLUMN_ENROLLMENT_GRADE +
                " FROM " + DBHelper.TABLE_COURSE + " c " +
                "INNER JOIN " + DBHelper.TABLE_ENROLLMENT + " e ON c." + DBHelper.COLUMN_COURSE_ID + " = e." + DBHelper.COLUMN_ENROLLMENT_COURSE_ID + " " +
                "WHERE e." + DBHelper.COLUMN_ENROLLMENT_STUDENT_ID + " = ?";

        Cursor cursor = db.rawQuery(query, new String[]{studentId});

        if (cursor.moveToFirst()) {
            do {
                GradeInfo info = new GradeInfo(
                        cursor.getString(cursor.getColumnIndexOrThrow(DBHelper.COLUMN_COURSE_ID)),
                        cursor.getString(cursor.getColumnIndexOrThrow(DBHelper.COLUMN_COURSE_NAME)),
                        cursor.getFloat(cursor.getColumnIndexOrThrow(DBHelper.COLUMN_COURSE_CREDITS)),
                        cursor.getFloat(cursor.getColumnIndexOrThrow(DBHelper.COLUMN_ENROLLMENT_GRADE))
                );
                gradeInfos.add(info);
            } while (cursor.moveToNext());
        }
        cursor.close();
        return gradeInfos;
    }

    public boolean isEnrolled(String studentId, String courseId) {
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = db.query(DBHelper.TABLE_ENROLLMENT, null,
                DBHelper.COLUMN_ENROLLMENT_STUDENT_ID + "=? AND " +
                        DBHelper.COLUMN_ENROLLMENT_COURSE_ID + "=?",
                new String[]{studentId, courseId}, null, null, null);

        boolean exists = cursor.getCount() > 0;
        cursor.close();
        return exists;
    }

    public static class GradeInfo {
        private String courseId;
        private String courseName;
        private float credits;
        private float grade;

        public GradeInfo(String courseId, String courseName, float credits, float grade) {
            this.courseId = courseId;
            this.courseName = courseName;
            this.credits = credits;
            this.grade = grade;
        }

        public String getCourseId() { return courseId; }
        public String getCourseName() { return courseName; }
        public float getCredits() { return credits; }
        public float getGrade() { return grade; }
    }
}
