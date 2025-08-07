package com.kimsang.mybatispractice.domain;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PhoneNumber {
  private String countryCode;
  private String stateCode;
  private String number;

  public PhoneNumber(String string) {
    if (string != null) {
      String[] parts = string.split("-");
      if (parts.length > 0) this.countryCode = parts[0];
      if (parts.length > 1) this.stateCode = parts[1];
      if (parts.length > 2) this.number = parts[2];
    }
  }

  @JsonIgnore
  public String getAsString() {
    return countryCode + "-" + stateCode + "-" + number;
  }
}
