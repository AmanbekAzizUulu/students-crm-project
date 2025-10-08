package com.dandaev.edu.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/students")
public class StudentVIEWController {

    @GetMapping
    public String showStudentsPage() {
        return "students";
    }

    @GetMapping("/index")
    public String showIndexPage() {
        return "index";
    }
}
