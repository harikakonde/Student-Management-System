package com.studentRepository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.studentEntity.Student;

public interface StudentRepository extends JpaRepository<Student, Long>{

}
