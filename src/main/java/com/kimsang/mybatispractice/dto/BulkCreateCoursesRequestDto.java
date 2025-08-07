package com.kimsang.mybatispractice.dto;

import lombok.Data;

import java.util.List;

@Data
public class BulkCreateCoursesRequestDto {
  List<CreateCourseRequestDto> courses;
}
