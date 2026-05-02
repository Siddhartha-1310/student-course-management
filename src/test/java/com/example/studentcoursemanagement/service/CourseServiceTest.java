package com.example.studentcoursemanagement.service;

import com.example.studentcoursemanagement.model.Course;
import com.example.studentcoursemanagement.model.CourseForm;
import com.example.studentcoursemanagement.model.Student;
import com.example.studentcoursemanagement.repository.CourseRepository;
import com.example.studentcoursemanagement.repository.StudentRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicReference;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class CourseServiceTest {

	@Mock
	private CourseRepository courseRepository;

	@Mock
	private StudentRepository studentRepository;

	@InjectMocks
	private CourseService courseService;

	@Test
	void createCourse_shouldAttachSelectedStudents() {
		CourseForm form = new CourseForm();
		form.setTitle("Web Technologies");
		form.setCourseCode("CSE-801");
		form.setCredits(3);
		form.setInstructorName("Dr. T. Joseph");
		form.setStudentIds(List.of(1L, 2L));

		Student firstStudent = new Student(1L, "Asha", "asha@test.com", 20, "CS", new LinkedHashSet<>());
		Student secondStudent = new Student(2L, "Nikhil", "nikhil@test.com", 21, "IT", new LinkedHashSet<>());

		AtomicReference<Course> savedReference = new AtomicReference<>();

		when(courseRepository.save(any(Course.class))).thenAnswer(invocation -> {
			Course course = invocation.getArgument(0);
			course.setId(90L);
			savedReference.set(course);
			return course;
		});
		when(studentRepository.findAllById(List.of(1L, 2L))).thenReturn(List.of(firstStudent, secondStudent));
		when(studentRepository.saveAll(any())).thenAnswer(invocation -> invocation.getArgument(0));
		when(courseRepository.findByIdWithStudents(90L)).thenAnswer(invocation -> Optional.of(savedReference.get()));

		Course savedCourse = courseService.createCourse(form);

		assertThat(savedCourse.getId()).isEqualTo(90L);
		assertThat(savedCourse.getStudents()).contains(firstStudent, secondStudent);
		assertThat(firstStudent.getCourses()).contains(savedCourse);
	}

	@Test
	void updateCourse_shouldReplaceAssignedStudents() {
		Course existingCourse = new Course(7L, "Old Course", "CSE-901", 3, "Dr. M", new LinkedHashSet<>());
		Student oldStudent = new Student(10L, "Old Student", "old@student.com", 20, "ECE", new LinkedHashSet<>());
		Student newStudent = new Student(11L, "New Student", "new@student.com", 22, "CS", new LinkedHashSet<>());
		oldStudent.addCourse(existingCourse);

		CourseForm form = new CourseForm();
		form.setTitle("Updated Course");
		form.setCourseCode("CSE-902");
		form.setCredits(4);
		form.setInstructorName("Dr. N");
		form.setStudentIds(List.of(11L));

		when(courseRepository.findByIdWithStudents(7L)).thenReturn(Optional.of(existingCourse));
		when(studentRepository.findAllById(List.of(11L))).thenReturn(List.of(newStudent));
		when(courseRepository.save(existingCourse)).thenReturn(existingCourse);
		when(studentRepository.saveAll(any())).thenAnswer(invocation -> {
			Iterable<Student> students = invocation.getArgument(0);
			List<Student> savedStudents = new ArrayList<>();
			students.forEach(savedStudents::add);
			return savedStudents;
		});

		Course updatedCourse = courseService.updateCourse(7L, form);

		assertThat(updatedCourse.getTitle()).isEqualTo("Updated Course");
		assertThat(updatedCourse.getCourseCode()).isEqualTo("CSE-902");
		assertThat(updatedCourse.getStudents()).containsOnly(newStudent);
		assertThat(oldStudent.getCourses()).doesNotContain(existingCourse);
	}
}
