package com.StsudentsManagementSystem.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.StsudentsManagementSystem.entity.Student;
import com.StsudentsManagementSystem.service.StudentService;

@Controller
public class StudentController {

    @Autowired
    private StudentService service;

    @GetMapping("/home")
    public String home() {
        return "home";
    }

    @GetMapping("/students")
    public String getAllStudent(Model model) {
        model.addAttribute("students", service.getAllStudent());
        return "students";
    }

    @GetMapping("/students/new")
    public String createStudentForm(Model model) {
        model.addAttribute("student", new Student());
        return "create-student";
    }

    @PostMapping("/students")
    public String saveStudent(@ModelAttribute("student") Student student) {
        service.saveStudent(student);
        return "redirect:/students";
    }

    @GetMapping("/students/edit/{id}")
    public String editStudentForm(@PathVariable int id, Model model) {
        model.addAttribute("student", service.getById(id));
        return "edit-student";
    }

    @PostMapping("/students/update/{id}")
    public String updateStudent(@PathVariable int id,
                                @ModelAttribute("student") Student student) {

        Student existing = service.getById(id);
        existing.setFirstName(student.getFirstName());
        existing.setLastName(student.getLastName());
        existing.setEmail(student.getEmail());

        service.updateStudent(existing);
        return "redirect:/students";
    }

   
    @GetMapping
    ("/students/{id}")
    public String deleteById(@PathVariable int id) {
        service.deleteById(id);
        return "redirect:/students";
    }
}
