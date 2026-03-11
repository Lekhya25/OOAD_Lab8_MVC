package com.example.mvc.service;

import org.springframework.stereotype.Service;
import java.util.List;
import com.example.mvc.model.Student;
import com.example.mvc.repository.StudentRepository;

@Service
public class StudentService {

    private final StudentRepository repository;

    public StudentService(StudentRepository repository) {
        this.repository = repository;
    }

    public List<Student> getAllStudents() {
        return repository.findAll();
    }

    public void saveStudent(Student student) {
        repository.save(student);
    }
}