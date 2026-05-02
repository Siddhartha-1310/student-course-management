package com.example.studentcoursemanagement.service;

import com.example.studentcoursemanagement.exception.ResourceNotFoundException;
import com.example.studentcoursemanagement.model.Course;
import com.example.studentcoursemanagement.model.CourseForm;
import com.example.studentcoursemanagement.model.Student;
import com.example.studentcoursemanagement.repository.CourseRepository;
import com.example.studentcoursemanagement.repository.StudentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

@Service
@Transactional(readOnly = true)
public class CourseService {

	private final CourseRepository courseRepository;
	private final StudentRepository studentRepository;

	public CourseService(CourseRepository courseRepository, StudentRepository studentRepository) {
		this.courseRepository = courseRepository;
		this.studentRepository = studentRepository;
	}

	public List<Course> getAllCourses() {
		return courseRepository.findAllWithStudents();
	}

	public List<Course> getAllCoursesForSelection() {
		return courseRepository.findAllByOrderByTitleAsc();
	}

	public long getCourseCount() {
		return courseRepository.count();
	}

	public CourseForm getCourseFormById(Long id) {
		Course course = courseRepository.findByIdWithStudents(id)
				.orElseThrow(() -> new ResourceNotFoundException("Course with id " + id + " was not found."));
		return mapToForm(course);
	}

	@Transactional
	public Course createCourse(CourseForm courseForm) {
		Course course = new Course();
		copyCourseData(course, courseForm);
		Course savedCourse = courseRepository.save(course);

		List<Student> selectedStudents = resolveStudents(courseForm.getStudentIds());
		selectedStudents.forEach(student -> student.addCourse(savedCourse));
		if (!selectedStudents.isEmpty()) {
			studentRepository.saveAll(selectedStudents);
		}

		return courseRepository.findByIdWithStudents(savedCourse.getId()).orElse(savedCourse);
	}

	@Transactional
	public Course updateCourse(Long id, CourseForm courseForm) {
		Course existingCourse = courseRepository.findByIdWithStudents(id)
				.orElseThrow(() -> new ResourceNotFoundException("Course with id " + id + " was not found."));

		Set<Student> previouslyAssignedStudents = new LinkedHashSet<>(existingCourse.getStudents());
		previouslyAssignedStudents.forEach(student -> student.removeCourse(existingCourse));

		copyCourseData(existingCourse, courseForm);

		List<Student> selectedStudents = resolveStudents(courseForm.getStudentIds());
		selectedStudents.forEach(student -> student.addCourse(existingCourse));

		Course savedCourse = courseRepository.save(existingCourse);

		Set<Student> affectedStudents = new LinkedHashSet<>(previouslyAssignedStudents);
		affectedStudents.addAll(selectedStudents);
		if (!affectedStudents.isEmpty()) {
			studentRepository.saveAll(affectedStudents);
		}

		return savedCourse;
	}

	private void copyCourseData(Course course, CourseForm courseForm) {
		course.setTitle(courseForm.getTitle().trim());
		course.setCourseCode(courseForm.getCourseCode().trim());
		course.setCredits(courseForm.getCredits());
		course.setInstructorName(courseForm.getInstructorName().trim());
	}

	private List<Student> resolveStudents(List<Long> studentIds) {
		if (studentIds == null || studentIds.isEmpty()) {
			return Collections.emptyList();
		}
		return studentRepository.findAllById(studentIds);
	}

	private CourseForm mapToForm(Course course) {
		CourseForm courseForm = new CourseForm();
		courseForm.setId(course.getId());
		courseForm.setTitle(course.getTitle());
		courseForm.setCourseCode(course.getCourseCode());
		courseForm.setCredits(course.getCredits());
		courseForm.setInstructorName(course.getInstructorName());
		courseForm.setStudentIds(course.getStudents().stream().map(Student::getId).toList());
		return courseForm;
	}
}
