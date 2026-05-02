package com.example.studentcoursemanagement.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;

import java.util.LinkedHashSet;
import java.util.Set;

@Entity
@Table(name = "courses")
public class Course {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(name = "course_title", nullable = false, length = 100)
	private String title;

	@Column(name = "course_code", nullable = false, unique = true, length = 20)
	private String courseCode;

	@Column(nullable = false)
	private Integer credits;

	@Column(name = "instructor_name", nullable = false, length = 60)
	private String instructorName;

	@ManyToMany(mappedBy = "courses")
	private Set<Student> students = new LinkedHashSet<>();

	public Course() {
	}

	public Course(Long id, String title, String courseCode, Integer credits, String instructorName,
			Set<Student> students) {
		this.id = id;
		this.title = title;
		this.courseCode = courseCode;
		this.credits = credits;
		this.instructorName = instructorName;
		this.students = students;
	}

	public void addStudent(Student student) {
		this.students.add(student);
		student.getCourses().add(this);
	}

	public void removeStudent(Student student) {
		this.students.remove(student);
		student.getCourses().remove(this);
	}

	public void clearStudents() {
		new LinkedHashSet<>(students).forEach(this::removeStudent);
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

	public Set<Student> getStudents() {
		return students;
	}

	public void setStudents(Set<Student> students) {
		this.students = students;
	}

	@Override
	public String toString() {
		return "Course{" +
				"id=" + id +
				", title='" + title + '\'' +
				", courseCode='" + courseCode + '\'' +
				", credits=" + credits +
				", instructorName='" + instructorName + '\'' +
				'}';
	}
}
