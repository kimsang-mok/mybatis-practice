package com.kimsang.mybatispractice.util;

import com.kimsang.mybatispractice.dto.PaginationResponseDto;

import java.util.List;

public class PaginationUtil {
  public static <T> PaginationResponseDto<T> toPaginatedResponse(
      List<T> records,
      long totalRecords,
      int size,
      int currentPage
  ) {
    int totalPages = (int) Math.ceil((double) totalRecords / size);

    return new PaginationResponseDto<>(
        currentPage,
        size,
        totalRecords,
        totalPages,
        records
    );
  }
}
