package com.studentmanagement.student.dto;


import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class StudentRequestDTO {

    String name;

    String email;

    Long phone;

    String address;
}
