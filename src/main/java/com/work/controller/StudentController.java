package com.work.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.work.dto.StudentDto;
import com.work.model.Student;
import com.work.service.StudentService;

@RestController
@RequestMapping("/student")
public class StudentController {

	@Autowired
	private StudentService studentService;

	@GetMapping
	public List<Student> getAllStudent() {
		return studentService.getAll();
	}

	@PostMapping
	public Student createStudent(@RequestBody Student st) {
		return studentService.createStudent(st);
	}

	@GetMapping("/{id}")
	public Student getOne(@PathVariable Long id) {
		return studentService.getOne(id);
	}

	@PutMapping("/{id}")
	public Student updateStudent(@PathVariable Long id, @RequestBody Student st) {
		return studentService.updateStudent(id, st);
	}

	@DeleteMapping("/{id}")
	public String deleteStudent(@PathVariable Long id) {
		studentService.deleteStudent(id);
		return "Student Deleted Successfully";

	}
	
	@GetMapping("/details/{id}")
	public StudentDto getStudentDetails(@PathVariable Long id) {
	    return studentService.getStudentDetails(id);
	}

}
