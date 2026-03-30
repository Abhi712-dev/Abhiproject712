package com.example.Studentmanagement.service;

import com.example.Studentmanagement.Entity.Student;
import com.example.Studentmanagement.dto.StudentDto;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

public interface StudentService {

    StudentDto createStudent(StudentDto studentDto,MultipartFile image) throws IOException;

    List<StudentDto> getAllStudents();

    StudentDto getStudentById(Long id);

    void deleteStudent(Long id);

    Student updateStudent(Long id ,Student newData);


}
