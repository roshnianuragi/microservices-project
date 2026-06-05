package com.work.dto;

public class StudentDto {

	private Long id;
	private String name;
	private String course;
	private String email;

	private AddressDto address;
	private MarksDto marks;

	public StudentDto(Long id, String name, String course, String email, AddressDto address, MarksDto marks) {
		super();
		this.id = id;
		this.name = name;
		this.course = course;
		this.email = email;
		this.address = address;
		this.marks = marks;
	}

	public StudentDto(String name, String course, String email, AddressDto address, MarksDto marks) {
		super();
		this.name = name;
		this.course = course;
		this.email = email;
		this.address = address;
		this.marks = marks;
	}

	public StudentDto() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getCourse() {
		return course;
	}

	public void setCourse(String course) {
		this.course = course;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public AddressDto getAddress() {
		return address;
	}

	public void setAddress(AddressDto address) {
		this.address = address;
	}

	public MarksDto getMarks() {
		return marks;
	}

	public void setMarks(MarksDto marks) {
		this.marks = marks;
	}

}
