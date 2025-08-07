package com.kimsang.mybatispractice.dto;

import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

@Data
public class SearchCoursesRequestDto {
  String searchBy;
  Integer tutorId;
  String courseName;

  @DateTimeFormat(pattern = "yyyy-MM-dd")
  LocalDate startDate;

  @DateTimeFormat(pattern = "yyyy-MM-dd")
  LocalDate endDate;
}
