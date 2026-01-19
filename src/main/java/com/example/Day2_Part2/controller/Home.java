package com.example.Day2_Part2.controller;

import com.example.Day2_Part2.models.StudentModel;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Home {
    @GetMapping("/")
    public StudentModel getStudent(){
        StudentModel student= new StudentModel(1,"Ashutosh","ashutosh02@gmail.com");
        return student;
    }


}
