package com.kimsang.mybatispractice.controller;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.kimsang.mybatispractice.domain.Course;
import com.kimsang.mybatispractice.domain.Tutor;
import com.kimsang.mybatispractice.dto.BulkCreateCoursesRequestDto;
import com.kimsang.mybatispractice.dto.PaginationResponseDto;
import com.kimsang.mybatispractice.dto.SearchCoursesByTutorsRequestDto;
import com.kimsang.mybatispractice.dto.SearchCoursesRequestDto;
import com.kimsang.mybatispractice.mapper.CourseMapper;
import com.kimsang.mybatispractice.util.PaginationUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@Slf4j
@RestController
@RequestMapping("/api/courses")
@RequiredArgsConstructor
public class CourseController {
  private final CourseMapper courseMapper;

  private final ObjectMapper objectMapper;


  @PostMapping("/bulk")
  public void bulkCreate(@RequestBody BulkCreateCoursesRequestDto requestDto) {
    List<Course> courses = requestDto.getCourses().stream()
        .map(course -> Course.builder()
            .courseId(null)
            .name(course.getName())
            .description(course.getDescription())
            .startDate(course.getStartDate())
            .endDate(course.getEndDate())
            .tutor(Tutor.builder().tutorId(course.getTutorId()).build())
            .build()
        ).toList();

    courseMapper.insertCourses(courses);
  }


  @GetMapping
  public List<Course> searchCourses(@ModelAttribute SearchCoursesRequestDto params) {
    log.info("Params: {}", params);

    Map<String, Object> paramMap = objectMapper.convertValue(params, new TypeReference<>() {
    });

    return courseMapper.searchCourses(paramMap);
  }

  @GetMapping("/by-tutors")
  public PaginationResponseDto<Course> searchCoursesByTutor(@ModelAttribute SearchCoursesByTutorsRequestDto params) {
    Map<String, Object> paramMap = objectMapper.convertValue(params, new TypeReference<>() {
    });


    log.info("tutorIds: {}", params.getTutorIds());

    var courses = courseMapper.searchCoursesByTutors(paramMap);
    var total = courseMapper.searchCoursesByTutorsCount(paramMap);

    return PaginationUtil.toPaginatedResponse(courses, total, params.getSize(), params.getPage());
  }
}
