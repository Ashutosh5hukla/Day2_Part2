package com.example.Day2_Part2.controller;

import com.example.Day2_Part2.models.StudentModel;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;

@RestController
public class Home {
    @GetMapping("/")
    public ArrayList<StudentModel> getStudent(){
        ArrayList<StudentModel> list=new ArrayList<>();
        int[] ids = {1, 2, 3, 4, 5};
        String[] names = {"Ashutosh", "Ram", "Rohan", "Ravi", "Sham"};
        String[] emails = {
                "ashutosh02@gmail.com",
                "ram01@gmail.com",
                "roham023@gmail.com",
                "ravi03@gmail.com",
                "sham34@gmail.com"
        };
        for (int i = 0; i < ids.length; i++) {
            list.add(new StudentModel(ids[i], names[i], emails[i]));
        }
        return list;
    }
}
