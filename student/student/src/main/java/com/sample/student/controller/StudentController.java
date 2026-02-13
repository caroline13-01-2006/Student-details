package com.sample.student.controller;
import java.util.List;
import java.util.Optional;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sample.student.model.Student;
import com.sample.student.repository.StudentRepo;
import com.sample.student.service.StudentService;

@RestController
@RequestMapping("/students")
public class StudentController {
      private final StudentService service;
      private final StudentRepo repo;

    public StudentController(StudentService service, StudentRepo repo) {
        this.service = service;
        this.repo = repo;
    
}
@PostMapping("/signup")
  public Student signup(@RequestBody Student student) {
        return repo.save(student);
    }
@PostMapping("/login")
    public Object login(@RequestBody Student student) {
        Optional<Student> existingStudent = repo.findByEmail(student.getEmail());
        if (existingStudent.isPresent() && existingStudent.get().getPassword().equals(student.getPassword())) {
            return existingStudent.get();
        }
        return "Invalid credentials";
    }
    @PostMapping
    public Student addStudent(@RequestBody Student student) {
        return service.saveStudent(student);
    }
@GetMapping
    public List<Student> getAllStudents() {
        return service.getAllStudents();
    }
   
}
