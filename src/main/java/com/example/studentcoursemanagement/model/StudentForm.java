package com.example.studentcoursemanagement.model;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.ArrayList;
import java.util.List;

public class StudentForm {

	private Long id;

	@NotBlank(message = "Student name is required.")
	@Size(min = 3, max = 60, message = "Student name must be between 3 and 60 characters.")
	private String fullName;

	@NotBlank(message = "Email is required.")
	@Email(message = "Enter a valid email address.")
	private String email;

	@NotNull(message = "Age is required.")
	@Min(value = 17, message = "Age should be at least 17.")
	@Max(value = 60, message = "Age should not be more than 60.")
	private Integer age;

	@NotBlank(message = "Department is required.")
	@Size(min = 2, max = 50, message = "Department must be between 2 and 50 characters.")
	private String department;

	private List<Long> courseIds = new ArrayList<>();

	public StudentForm() {
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getFullName() {
		return fullName;
	}

	public void setFullName(String fullName) {
		this.fullName = fullName;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public Integer getAge() {
		return age;
	}

	public void setAge(Integer age) {
		this.age = age;
	}

	public String getDepartment() {
		return department;
	}

	public void setDepartment(String department) {
		this.department = department;
	}

	public List<Long> getCourseIds() {
		return courseIds;
	}

	public void setCourseIds(List<Long> courseIds) {
		this.courseIds = courseIds;
	}
}
