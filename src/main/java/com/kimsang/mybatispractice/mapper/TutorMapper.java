package com.kimsang.mybatispractice.mapper;

import com.kimsang.mybatispractice.domain.Tutor;

import java.util.Optional;

public interface TutorMapper {
  Optional<Tutor> findTutorWithCourses(int tutorId);

  Optional<Tutor> findTutorById(int id);
}
