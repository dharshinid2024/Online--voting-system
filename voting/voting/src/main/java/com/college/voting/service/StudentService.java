package com.college.voting.service;

import com.college.voting.model.Student;
import com.college.voting.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class StudentService {
    @Autowired
    StudentRepository repo;
    public List<Student> getAllStudent() {
        return repo.findAll();

    }

    public void addStudent(Student student) {
        repo.save(student);
    }

    public Student getStudentById(int id) {
        return repo.findById(id).orElse(null);
    }

    public void updateStudent(Student student) {
        repo.save(student);
    }


    public void deleteStudent(int id) {
        repo.deleteById(id);
    }

    public String vote(int id) {
        Student student = repo.findById(id).orElse(null);

        if (student == null) {
            return "Student not found";
        }

        if (student.isVoted()) {
            return "Already voted";
        }

        student.setVoted(true);
        repo.save(student);

        return "Vote submitted successfully";
    }
}