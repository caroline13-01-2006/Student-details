package com.sample.student.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.sample.student.model.Student;
import com.sample.student.repository.StudentRepo;

// DAY 2: Service contains business logic
@Service
public class StudentService {
    private final StudentRepo repo;
    public StudentService(StudentRepo repo) {
        this.repo = repo;
    }

    // DAY 2: Save student
    public Student saveStudent(Student student) {
        return repo.save(student);
    }

    // DAY 2: Get all students
    public List<Student> getAllStudents() {
        return repo.findAll();
    }

    public Optional <Student> getStudentByEmail(String email) {
    return repo.findByEmail(email);
}

}