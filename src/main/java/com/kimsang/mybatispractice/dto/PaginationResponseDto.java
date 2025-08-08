package com.kimsang.mybatispractice.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class PaginationResponseDto<T> {
  Integer currentPage;
  Integer pageSize;
  Long totalRecords;
  Integer totalPages;
  List<T> records;
}
