package com.kimsang.mybatispractice.mapper;

import com.kimsang.mybatispractice.domain.Student;
import com.kimsang.mybatispractice.dto.UpdateStudentRequestDto;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.ResultMap;
import org.apache.ibatis.annotations.Select;

import java.util.List;
import java.util.Optional;

public interface StudentMapper {
  List<Student> findAllStudents();

  void insertStudent(Student student);

  @ResultMap("StudentWithAddressNestedSelect")
  @Select("""
        SELECT * FROM students WHERE student_id = #{id} 
      """)
  Optional<Student> findStudentById(int id);

  Optional<Student> selectStudentWithAddress(int id);

  void updateStudent(@Param("studentId") Integer studentId, @Param("student") UpdateStudentRequestDto student);

  @Delete("""
          DELETE FROM students WHERE student_id = #{id}
      """)
  void deleteStudent(Integer id);
}
