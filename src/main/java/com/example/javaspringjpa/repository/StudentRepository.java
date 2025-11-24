package com.example.javaspringjpa.repository;

import com.example.javaspringjpa.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Integer > {

}
