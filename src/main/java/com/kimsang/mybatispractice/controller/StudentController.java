package com.kimsang.mybatispractice.controller;

import com.kimsang.mybatispractice.domain.Address;
import com.kimsang.mybatispractice.domain.PhoneNumber;
import com.kimsang.mybatispractice.domain.Student;
import com.kimsang.mybatispractice.dto.CreateUserRequestDto;
import com.kimsang.mybatispractice.dto.UpdateStudentRequestDto;
import com.kimsang.mybatispractice.mapper.StudentMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/students")
@RequiredArgsConstructor
public class StudentController {
  private final StudentMapper studentMapper;

  @GetMapping
  public List<Student> getAllStudents() {
    return studentMapper.findAllStudents();
  }

  @PostMapping
  public void insertUser(@RequestBody CreateUserRequestDto dto) {
    var student = new Student();
    student.setName(dto.getName());
    student.setEmail(dto.getEmail());
    student.setAddress(Address.builder().addressId(dto.getAddressId()).build());
    student.setPhone(
        new PhoneNumber(dto.getCountryCode(), dto.getStateCode(), dto.getNumber())
    );

    studentMapper.insertStudent(student);
  }

  @GetMapping("/{studentId}")
  public Optional<Student> getStudentById(@PathVariable("studentId") Integer studentId) {
    return studentMapper.findStudentById(studentId);
  }

  @GetMapping("/{studentId}/address")
  public Optional<Student> selectStudentAddressById(@PathVariable("studentId") Integer studentId) {
    return studentMapper.selectStudentWithAddress(studentId);
  }

  @PatchMapping("/{studentId}")
  public void updateStudent(
      @PathVariable("studentId") Integer studentId,
      @RequestBody UpdateStudentRequestDto requestDto
  ) {
    try {
      studentMapper.findStudentById(studentId).orElseThrow(() -> new Exception("Not found"));
      studentMapper.updateStudent(studentId, requestDto);
    } catch (Exception ex) {
      throw new RuntimeException(ex);
    }
  }

  @DeleteMapping("/{studentId}")
  public void deleteStudent(@PathVariable("studentId") Integer studentId) {
    studentMapper.deleteStudent(studentId);
  }
}
