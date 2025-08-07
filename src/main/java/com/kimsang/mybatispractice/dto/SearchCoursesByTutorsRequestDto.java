package com.kimsang.mybatispractice.dto;

import lombok.Data;

import java.util.List;

@Data
public class SearchCoursesByTutorsRequestDto {
  List<Integer> tutorIds;
}
