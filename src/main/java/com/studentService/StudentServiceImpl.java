package com.studentService;

import java.util.List;

import com.studentEntity.Student;
import com.studentRepository.StudentRepository;

public class StudentServiceImpl {
	private final StudentRepository repo;
	public StudentServiceImpl(StudentRepository repo) {
		this.repo = repo;
	}
	public Student saveStudent(Student student ) {
		return repo.save(student);
		
	}
	public List<Student>getAllStudents() {
		return repo.findAll();
	}
	public Student getStudentById(Long id) {
		return repo.findById(id).orElse(null);
	}
	 public Student updateStudent(Long id, Student student) {
		 Student s = repo.findById(id).orElse(null);
		 if (s != null) {
			 s.setName(student.getName());
			 s.setEmail(student.getEmail());
			 s.setCourse(student.getCourse());
			 return repo.save(s);
		 }
		 return null;
	 }
	 public void deleteStudent(Long id) {
		 repo.deleteById(id);
	 }
}
