package com.kimsang.mybatispractice.dto;

import lombok.Data;

import java.util.Date;

@Data
public class CreateCourseRequestDto {
  String name;
  String description;
  Date startDate;
  Date endDate;
  Integer tutorId;
}
