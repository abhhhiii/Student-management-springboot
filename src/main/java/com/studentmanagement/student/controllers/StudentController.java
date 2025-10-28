package com.studentmanagement.student.controllers;


import com.studentmanagement.student.Mapper.StudentMapper;
import com.studentmanagement.student.dto.StudentRequestDTO;
import com.studentmanagement.student.dto.StudentRespondDTO;
import com.studentmanagement.student.entities.Student;
import com.studentmanagement.student.repositories.StudentRepository;
import com.studentmanagement.student.service.StudentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
@Tag(name = "Student", description = "API for managing students")
public class StudentController {
    private final StudentService studentService;
    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @Operation(summary = "Create Student")
    @PostMapping
    public ResponseEntity<StudentRespondDTO> createStudent(@RequestBody StudentRequestDTO studentRequestDTO) {
        StudentRespondDTO studentRespondDTO = studentService.createStudent(studentRequestDTO);
        return ResponseEntity.ok().body(studentRespondDTO);
    }

    @GetMapping
    @Operation(summary = "Get all Students")
    public ResponseEntity<List<StudentRespondDTO>> getAllStudents() {
        List<StudentRespondDTO> studentRespondDTO = studentService.getAllStudents();
        return ResponseEntity.ok().body(studentRespondDTO);
    }

}


