package com.kimsang.mybatispractice.domain;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Tutor {
  private Integer tutorId;
  private String name;
  private String email;
  private Address address;
  private List<Course> courses;
}
