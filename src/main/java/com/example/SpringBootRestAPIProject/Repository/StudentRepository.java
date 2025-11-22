package com.example.SpringBootRestAPIProject.Repository;

import com.example.SpringBootRestAPIProject.Entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student,Integer> {
}
