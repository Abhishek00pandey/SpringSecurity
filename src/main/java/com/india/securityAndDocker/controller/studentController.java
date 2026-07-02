package com.india.securityAndDocker.controller;

import com.india.securityAndDocker.model.Student;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
public class studentController {


    private List<Student> student=new ArrayList<>(List.of(
            new Student(21,"abhishek",100),
            new Student(21,"sneha",100
            )
    ));

    @GetMapping("/students")
    public List<Student> getStudents(){
        return student;

    }

    @PostMapping("/students")
    public Student addStudent(@RequestBody Student newStudent) {
        student.add(newStudent);
        return newStudent;
    }
}
