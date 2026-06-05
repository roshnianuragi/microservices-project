package com.work.dto;

public class MarksDto {
	private Long id;
	private String projectName;
	private int marks;

	public MarksDto(Long id, String projectName, int marks) {
		super();
		this.id = id;
		this.projectName = projectName;
		this.marks = marks;
	}

	public MarksDto(String projectName, int marks) {
		super();
		this.projectName = projectName;
		this.marks = marks;
	}

	public MarksDto() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getProjectName() {
		return projectName;
	}

	public void setProjectName(String projectName) {
		this.projectName = projectName;
	}

	public int getMarks() {
		return marks;
	}

	public void setMarks(int marks) {
		this.marks = marks;
	}

}
