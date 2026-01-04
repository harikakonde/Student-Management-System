package com.studentController;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.studentEntity.Student;
import com.studentService.StudentService;

public class StudentController {
	private final StudentService service;
	public StudentController(StudentService service) {
		this.service = service;
	}
	@PostMapping
	public Student addStudent(@RequestBody Student student) {
		return service.saveStudent(student);
	}
	@GetMapping
	public List<Student>getAllStudents() {
		return service.getAllStudents();
	}
	

}
