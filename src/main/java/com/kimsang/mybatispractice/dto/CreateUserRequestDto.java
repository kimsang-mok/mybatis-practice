package com.kimsang.mybatispractice.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class CreateUserRequestDto {
  String name;
  String email;
  Integer addressId;
  String countryCode;
  String stateCode;
  String number;
}
