package com.studentmanagement.student.Mapper;

import com.studentmanagement.student.dto.StudentRequestDTO;
import com.studentmanagement.student.dto.StudentRespondDTO;
import com.studentmanagement.student.entities.Student;

public class StudentMapper {
    public static StudentRespondDTO toDTO(Student student) {
        StudentRespondDTO studentRespondDTO = new StudentRespondDTO();
        studentRespondDTO.setId(student.getId());
        studentRespondDTO.setName(student.getName());
        studentRespondDTO.setEmail(student.getEmail());
        studentRespondDTO.setPhone(student.getPhone());
        return studentRespondDTO;
    }

    public static Student toEntity(StudentRequestDTO studentRequestDTO) {
        Student student = new Student();
        student.setName(studentRequestDTO.getName());
        student.setEmail(studentRequestDTO.getEmail());
        student.setPhone(studentRequestDTO.getPhone());
        student.setAddress(studentRequestDTO.getAddress());
        return student;
    }
}
