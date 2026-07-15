package com.college.voting.controller;

import com.college.voting.model.Student;
import com.college.voting.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class StudentController {
    @Autowired
    StudentService s;
    @GetMapping("students")
    public List<Student> getAllStudent(){
        return s.getAllStudent();
    }
    @PostMapping("students")
    public String addStudent(@RequestBody Student student){
        s.addStudent(student);
        return "Student added";
    }
    @GetMapping("student/{id}")
    public Student getStudentById(@PathVariable int id){
        return s.getStudentById(id);
    }
    @PutMapping("students")
    public String updateStudent(@RequestBody Student student){
        s.updateStudent(student);
        return "Student updated";
    }
    @DeleteMapping("students/{id}")
    public String deleteStudent(@PathVariable int id){
        s.deleteStudent(id);
        return "Deleted Successfully";
    }
    @PutMapping("/students/{id}/vote")
    public String vote(@PathVariable int id) {
        return s.vote(id);
    }



}