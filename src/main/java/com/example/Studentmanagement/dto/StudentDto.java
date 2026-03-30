package com.example.Studentmanagement.dto;

public class StudentDto {

    private Long id;
    private String name;
    private String email;
    private String course;
    private String imagePath;


    public StudentDto() {}

    public String getImagePath() {
        return imagePath;
    }

    public void setImagePath(String imagePath) {
        this.imagePath = imagePath;
    }

    public StudentDto(Long id, String name, String email, String course, String imagePath) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.course = course;
        this.imagePath=imagePath;

    }

    // getters and setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getCourse() { return course; }
    public void setCourse(String course) { this.course = course; }



}
