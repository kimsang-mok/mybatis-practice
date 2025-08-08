package com.kimsang.mybatispractice.dto;

import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.List;

@Data
@EqualsAndHashCode(callSuper = false)
public class SearchCoursesByTutorsRequestDto extends PaginationRequestDto {
  List<Integer> tutorIds;
}
