package com.studentService;

import java.util.List;

import com.studentEntity.Student;

public interface StudentService {
	Student saveStudent(Student student);
	List<Student> getAllStudents();
	Student getStudentById(Long id, Student student);
	void deleteStudent(Long id);
	

}
