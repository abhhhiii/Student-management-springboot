package com.studentmanagement.student.service;

import com.studentmanagement.student.dto.StudentRequestDTO;
import com.studentmanagement.student.dto.StudentRespondDTO;

import java.util.List;

public interface StudentService {
    StudentRespondDTO createStudent(StudentRequestDTO studentRequestDTO);
    List<StudentRespondDTO> getAllStudents();
}
