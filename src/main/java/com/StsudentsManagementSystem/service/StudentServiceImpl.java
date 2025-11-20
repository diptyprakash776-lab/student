package com.StsudentsManagementSystem.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.StsudentsManagementSystem.entity.Student;
import com.StsudentsManagementSystem.repository.StudentRepository;

@Service
public class StudentServiceImpl implements StudentService {

    @Autowired
    private StudentRepository repo;

    @Override
    public List<Student> getAllStudent() {
        return repo.findAll();
    }

    @Override
    public Student saveStudent(Student student) {
        return repo.save(student);
    }

    @Override
    public Student getById(int id) {
        return repo.findById(id).get();
    }

    @Override
   public Student updateStudent(Student student) {
        return repo.save(student);
    }

    @Override
    public void deleteById(int id) {
        repo.deleteById(id);
    }
}

