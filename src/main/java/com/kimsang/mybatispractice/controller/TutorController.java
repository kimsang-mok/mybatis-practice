package com.kimsang.mybatispractice.controller;

import com.kimsang.mybatispractice.domain.Tutor;
import com.kimsang.mybatispractice.mapper.TutorMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@Slf4j
@RestController
@RequestMapping("/api/tutors")
@RequiredArgsConstructor
public class TutorController {
  private final TutorMapper tutorMapper;

  @GetMapping("/{tutorId}")
  public Optional<Tutor> findTutorById(@PathVariable("tutorId") Integer tutorId, @RequestParam("type") String type) {
    Optional<Tutor> result;
    if (type.equalsIgnoreCase("nested")) {
      log.info("Use nested select");
      result = tutorMapper.findTutorWithCourses(tutorId);
    } else {
      log.info("Use JOIN statement");
      result = tutorMapper.findTutorById(tutorId);
    }

    log.info("Result: {}", result);
    return result;
  }
}
