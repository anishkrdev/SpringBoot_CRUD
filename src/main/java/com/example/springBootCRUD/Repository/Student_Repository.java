package com.example.springBootCRUD.Repository;

import com.example.springBootCRUD.Entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface Student_Repository extends JpaRepository<Student, Long> {
}