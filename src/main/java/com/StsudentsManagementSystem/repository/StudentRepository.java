package com.StsudentsManagementSystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.StsudentsManagementSystem.entity.Student;

public interface StudentRepository extends JpaRepository<Student, Integer> {

}
