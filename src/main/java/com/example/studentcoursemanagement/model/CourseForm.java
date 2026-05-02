package com.example.studentcoursemanagement.model;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

import java.util.ArrayList;
import java.util.List;

public class CourseForm {

	private Long id;

	@NotBlank(message = "Course title is required.")
	@Size(min = 3, max = 100, message = "Course title must be between 3 and 100 characters.")
	private String title;

	@NotBlank(message = "Course code is required.")
	@Pattern(regexp = "^[A-Z]{2,5}-\\d{3}$", message = "Use course code format like CSE-101.")
	private String courseCode;

	@NotNull(message = "Credits are required.")
	@Min(value = 1, message = "Credits should be at least 1.")
	@Max(value = 6, message = "Credits should not be more than 6.")
	private Integer credits;

	@NotBlank(message = "Instructor name is required.")
	@Size(min = 3, max = 60, message = "Instructor name must be between 3 and 60 characters.")
	private String instructorName;

	private List<Long> studentIds = new ArrayList<>();

	public CourseForm() {
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getCourseCode() {
		return courseCode;
	}

	public void setCourseCode(String courseCode) {
		this.courseCode = courseCode;
	}

	public Integer getCredits() {
		return credits;
	}

	public void setCredits(Integer credits) {
		this.credits = credits;
	}

	public String getInstructorName() {
		return instructorName;
	}

	public void setInstructorName(String instructorName) {
		this.instructorName = instructorName;
	}

	public List<Long> getStudentIds() {
		return studentIds;
	}

	public void setStudentIds(List<Long> studentIds) {
		this.studentIds = studentIds;
	}
}
