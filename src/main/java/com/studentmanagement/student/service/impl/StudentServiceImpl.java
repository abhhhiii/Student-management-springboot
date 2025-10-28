package com.studentmanagement.student.service.impl;

import com.studentmanagement.student.Mapper.StudentMapper;
import com.studentmanagement.student.dto.StudentRequestDTO;
import com.studentmanagement.student.dto.StudentRespondDTO;
import com.studentmanagement.student.entities.Student;
import com.studentmanagement.student.repositories.StudentRepository;
import com.studentmanagement.student.service.StudentService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;

    public StudentServiceImpl(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    @Override
    public StudentRespondDTO createStudent(StudentRequestDTO studentRequestDTO) {
        Student newStudent = studentRepository.save(StudentMapper.toEntity(studentRequestDTO));
        return StudentMapper.toDTO(newStudent);
    }

    @Override
    public List<StudentRespondDTO> getAllStudents() {
        List<Student> students = studentRepository.findAll();
        return students.stream().map(StudentMapper::toDTO).toList();
    }
}
