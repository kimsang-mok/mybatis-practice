package com.kimsang.mybatispractice.mapper;

import com.kimsang.mybatispractice.domain.Course;

import java.util.List;
import java.util.Map;

public interface CourseMapper {

  List<Course> findCoursesByTutorId(int id);

  List<Course> searchCourses(Map<String, Object> map);

  List<Course> searchCoursesByTutors(Map<String, Object> map);

  void insertCourses(List<Course> courses);
}
