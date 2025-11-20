package com.StsudentsManagementSystem.service;

import java.util.List;
import com.StsudentsManagementSystem.entity.Student;

public interface StudentService {

    List<Student> getAllStudent();

    Student saveStudent(Student student);

    Student getById(int id);

    Student updateStudent(Student student);

    void deleteById(int id);
}

