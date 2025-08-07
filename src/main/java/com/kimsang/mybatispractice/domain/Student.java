package com.kimsang.mybatispractice.domain;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Student {
  private Integer studentId;
  private String name;
  private String email;

  private Address address;

  private PhoneNumber phone;
}
