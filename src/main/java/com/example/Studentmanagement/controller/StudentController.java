package com.example.Studentmanagement.controller;

import com.example.Studentmanagement.Entity.Student;
import com.example.Studentmanagement.dto.StudentDto;
import com.example.Studentmanagement.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {

    private final StudentService service;

    public StudentController(StudentService service) {
        this.service = service;
    }

    @PostMapping(
            value = "/create",
            consumes = MediaType.MULTIPART_FORM_DATA_VALUE
    )
    public StudentDto createStudent(
            @RequestPart("student") StudentDto dto,
            @RequestPart("image") MultipartFile image)
            throws IOException {

        return service.createStudent(dto, image);
    }

    @GetMapping
    public List<StudentDto> getAllStudents() {
        return service.getAllStudents();
    }

    @GetMapping("/{id}")
    public StudentDto getStudent(@PathVariable Long id) {
        return service.getStudentById(id);
    }

    @DeleteMapping("/{id}")
    public void deleteStudent(@PathVariable Long id) {
        service.deleteStudent(id);
    }
    @PutMapping("/update/{id}")
    public ResponseEntity<Student> updateStudent(@PathVariable Long id,@RequestBody Student student){
        return ResponseEntity.ok(service.updateStudent(id, student));
    }

}
