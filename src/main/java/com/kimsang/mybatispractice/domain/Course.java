package com.kimsang.mybatispractice.domain;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Course {
  private Integer courseId;
  private String name;
  private String description;
  private Date startDate;
  private Date endDate;
  private Tutor tutor;
}
