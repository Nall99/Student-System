package com.example.system.repositories;

import com.example.system.models.StudentModel;
import org.springframework.data.jpa.repository.JpaRepository;


public interface StudentRepository extends JpaRepository<StudentModel, Long> { }
