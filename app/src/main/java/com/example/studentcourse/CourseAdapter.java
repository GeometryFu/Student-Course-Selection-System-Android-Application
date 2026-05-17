package com.example.studentcourse;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import java.util.List;

/**
 * 课程列表适配器，用于在ListView中显示课程卡片
 * 使用ViewHolder模式优化列表滚动性能
 */
public class CourseAdapter extends BaseAdapter {

    private List<Course> courses;
    private List<Float> grades;
    private LayoutInflater inflater;

    public CourseAdapter(LayoutInflater inflater, List<Course> courses, List<Float> grades) {
        this.inflater = inflater;
        this.courses = courses;
        this.grades = grades;
    }

    @Override
    public int getCount() {
        return courses.size();
    }

    @Override
    public Object getItem(int position) {
        return courses.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    /**
     * 获取并渲染指定位置的列表项视图
     * 使用convertView复用机制和ViewHolder模式避免重复findViewById
     */
    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        ViewHolder holder;

        if (convertView == null) {
            // 首次创建视图，加载布局并创建ViewHolder
            convertView = inflater.inflate(R.layout.item_course_card, parent, false);
            holder = new ViewHolder();
            holder.tvCourseEmoji = convertView.findViewById(R.id.tv_course_emoji);
            holder.tvCourseName = convertView.findViewById(R.id.tv_course_name);
            holder.tvCourseId = convertView.findViewById(R.id.tv_course_id);
            holder.tvCourseCredits = convertView.findViewById(R.id.tv_course_credits);
            holder.tvCourseGrade = convertView.findViewById(R.id.tv_course_grade);
            convertView.setTag(holder); // 将ViewHolder与视图绑定
        } else {
            // 复用已有视图，直接获取ViewHolder
            holder = (ViewHolder) convertView.getTag();
        }

        // 绑定数据到视图
        Course course = courses.get(position);
        holder.tvCourseName.setText(course.getCourseName());
        holder.tvCourseId.setText(course.getCourseId());
        holder.tvCourseCredits.setText(String.valueOf(course.getCredits()));

        // 根据成绩状态设置显示内容和颜色
        Float grade = grades.get(position);
        if (grade != null && grade >= 0) {
            holder.tvCourseGrade.setText(String.valueOf(grade));
            holder.tvCourseGrade.setTextColor(convertView.getContext().getResources().getColor(R.color.success));
        } else {
            holder.tvCourseGrade.setText("--");
            holder.tvCourseGrade.setTextColor(convertView.getContext().getResources().getColor(R.color.text_hint));
        }

        return convertView;
    }

    /**
     * ViewHolder内部类，缓存控件引用，避免重复查找
     */
    static class ViewHolder {
        TextView tvCourseEmoji;
        TextView tvCourseName;
        TextView tvCourseId;
        TextView tvCourseCredits;
        TextView tvCourseGrade;
    }
}
