package com.work.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import com.work.dto.AddressDto;
import com.work.dto.MarksDto;
import com.work.dto.StudentDto;
import com.work.model.Student;
import com.work.repository.StudentRepository;

@Service
public class StudentService {

	@Autowired
	private StudentRepository studentRepo;

	@Autowired
	private WebClient.Builder clientBuilder;

	public Student createStudent(Student st) {
		return studentRepo.save(st);
	}

	public Student getOne(Long id) {
		return studentRepo.findById(id).orElseThrow(() -> new RuntimeException("Student not found"));
	}

	public List<Student> getAll() {
		return studentRepo.findAll();
	}

	public Student updateStudent(Long id, Student st) {

		return studentRepo.findById(id).map((a) -> {

			a.setName(st.getName());
			a.setCourse(st.getCourse());
			a.setEmail(st.getEmail());

			return studentRepo.save(a);

		}).orElseThrow(() -> new RuntimeException("Student not found"));
	}

	public void deleteStudent(Long id) {
		studentRepo.deleteById(id);
	}

	public StudentDto getStudentDetails(Long id) {

		Student student = studentRepo.findById(id).orElseThrow(() -> new RuntimeException("Student not found"));

		AddressDto address = clientBuilder.build().get().uri("http://ADDRESSMICROSERVICE/address/student/{id}", id)
				.retrieve().bodyToMono(AddressDto.class).block();

		MarksDto marks = clientBuilder.build().get().uri("http://MARKSMICROSERVICE/marks/student/{id}", id).retrieve()
				.bodyToMono(MarksDto.class).block();

		StudentDto response = new StudentDto();

		response.setId(student.getId());
		response.setName(student.getName());
		response.setCourse(student.getCourse());
		response.setEmail(student.getEmail());

		response.setAddress(address);
		response.setMarks(marks);

		return response;
	}
}