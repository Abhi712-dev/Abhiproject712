package com.example.Studentmanagement.service;

import com.example.Studentmanagement.dto.StudentDto;
import com.example.Studentmanagement.Entity.Student;
import com.example.Studentmanagement.repository.StudentRepository;
import com.example.Studentmanagement.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class StudentServiceImpl implements StudentService {

    private final StudentRepository repository;

    public StudentServiceImpl(StudentRepository repository) {
        this.repository = repository;
    }


    // Map DTO to Entity
    private Student mapToEntity(StudentDto dto) {
        Student student = new Student();
        student.setId(dto.getId());
        student.setName(dto.getName());
        student.setEmail(dto.getEmail());
        student.setCourse(dto.getCourse());
        student.setImagePath(dto.getImagePath());
        return student;
    }

    // Map Entity to DTO
    private StudentDto mapToDto(Student student) {
        StudentDto dto = new StudentDto();
        dto.setId(student.getId());
        dto.setName(student.getName());
        dto.setEmail(student.getEmail());
        dto.setCourse(student.getCourse());
        dto.setImagePath(student.getImagePath());
        return dto;
    }



    @Override
    public List<StudentDto> getAllStudents() {
        return repository.findAll()
                .stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    @Override
    public StudentDto getStudentById(Long id) {
        Student student = repository.findById(id).orElse(null);
        return student != null ? mapToDto(student) : null;
    }

    @Override
    public void deleteStudent(Long id) {
        repository.deleteById(id);
    }

    private static final String UPLOAD_DIR =
            "src/main/resources/static/images/";

    @Override
    public StudentDto createStudent(StudentDto dto, MultipartFile image)
            throws IOException {

        if (image == null || image.isEmpty()) {
            throw new RuntimeException("Image is required");
        }

        // save image
        String fileName = System.currentTimeMillis()
                + "_" + image.getOriginalFilename();

        File folder = new File(UPLOAD_DIR);
        if (!folder.exists()) {
            folder.mkdirs();
        }

        Path path = Paths.get(UPLOAD_DIR + fileName);
        Files.write(path, image.getBytes());

        // map DTO → Entity
        Student student = mapToEntity(dto);
        student.setImagePath("/images/" + fileName);

        Student savedStudent = repository.save(student);
        return mapToDto(savedStudent);
    }

    @Override
     public  Student updateStudent(Long id, Student newData) {
        Student old = repository.findById(id).orElseThrow(()->new RuntimeException("Student not found"));
        old.setName(newData.getName());
        old.setEmail(newData.getEmail());
        old.setCourse(newData.getCourse());
        return repository.save(old);
    }

}
