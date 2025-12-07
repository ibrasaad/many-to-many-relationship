package com.example.schoolmangmentsoftware.repostiory;

import com.example.schoolmangmentsoftware.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student , Integer> {

    Student findStudentById(Integer id);

    Student findStudentByEmail(String email);
}
