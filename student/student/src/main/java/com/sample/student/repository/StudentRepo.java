package com.sample.student.repository;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import com.sample.student.model.Student;

public interface StudentRepo extends JpaRepository<Student, Long> {
    Optional <Student> findByEmail(String email);
}

