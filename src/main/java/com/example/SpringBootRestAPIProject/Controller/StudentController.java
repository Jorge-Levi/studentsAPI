package com.example.SpringBootRestAPIProject.Controller;

import com.example.SpringBootRestAPIProject.Entity.Student;
import com.example.SpringBootRestAPIProject.Repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class StudentController {

    @Autowired
    StudentRepository repo;

    @GetMapping("/students")
    public List<Student> getAllStudents(){
        return repo.findAll();
    }

    @GetMapping("/student/{id}")
    public Student getStudent(@PathVariable int id){
        return repo.findById(id).get();
    }

    @PostMapping("/student/add")
    @ResponseStatus(code = HttpStatus.CREATED)
    public void createStudent(@RequestBody Student student){
        repo.save(student);
    }

    @PutMapping("/student/update/{id}")
    public Student updateStudent(@PathVariable int id, @RequestBody Student newStudentData) {
        Student student = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found with id: " + id));

        student.setName(newStudentData.getName());
        student.setPercentage(newStudentData.getPercentage());
        student.setBranch(newStudentData.getBranch());

        return repo.save(student);
    }

    @DeleteMapping("/student/delete/{id}")
    public void deleteStudent(@PathVariable int id){
        Student student = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found with id: " + id));

        repo.deleteById(id);
    }

}
