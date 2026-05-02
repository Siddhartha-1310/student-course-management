package com.example.studentcoursemanagement.service;

import com.example.studentcoursemanagement.model.Course;
import com.example.studentcoursemanagement.model.Student;
import com.example.studentcoursemanagement.model.StudentForm;
import com.example.studentcoursemanagement.repository.CourseRepository;
import com.example.studentcoursemanagement.repository.StudentRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.LinkedHashSet;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class StudentServiceTest {

	@Mock
	private StudentRepository studentRepository;

	@Mock
	private CourseRepository courseRepository;

	@InjectMocks
	private StudentService studentService;

	@Test
	void createStudent_shouldMapFormAndAttachCourses() {
		StudentForm form = new StudentForm();
		form.setFullName("Ritika Sen");
		form.setEmail("ritika.sen@test.com");
		form.setAge(20);
		form.setDepartment("Computer Science");
		form.setCourseIds(List.of(11L));

		Course course = new Course();
		course.setId(11L);
		course.setTitle("Advanced Java");
		course.setCourseCode("CSE-601");
		course.setCredits(4);
		course.setInstructorName("Dr. P. Kapoor");

		when(courseRepository.findAllById(List.of(11L))).thenReturn(List.of(course));
		when(studentRepository.save(any(Student.class))).thenAnswer(invocation -> {
			Student student = invocation.getArgument(0);
			student.setId(50L);
			return student;
		});

		Student savedStudent = studentService.createStudent(form);

		assertThat(savedStudent.getId()).isEqualTo(50L);
		assertThat(savedStudent.getFullName()).isEqualTo("Ritika Sen");
		assertThat(savedStudent.getCourses()).contains(course);
		assertThat(course.getStudents()).contains(savedStudent);
	}

	@Test
	void updateStudent_shouldReplaceCourseAssignments() {
		Course oldCourse = new Course(1L, "Old Course", "CSE-701", 3, "Dr. A", new LinkedHashSet<>());
		Course newCourse = new Course(2L, "New Course", "CSE-702", 4, "Dr. B", new LinkedHashSet<>());

		Student existingStudent = new Student(5L, "Old Name", "old.mail@test.com", 19, "IT", new LinkedHashSet<>());
		existingStudent.addCourse(oldCourse);

		StudentForm form = new StudentForm();
		form.setFullName("Updated Name");
		form.setEmail("updated.mail@test.com");
		form.setAge(21);
		form.setDepartment("Computer Science");
		form.setCourseIds(List.of(2L));

		when(studentRepository.findByIdWithCourses(5L)).thenReturn(Optional.of(existingStudent));
		when(courseRepository.findAllById(List.of(2L))).thenReturn(List.of(newCourse));
		when(studentRepository.save(existingStudent)).thenReturn(existingStudent);

		Student updatedStudent = studentService.updateStudent(5L, form);

		assertThat(updatedStudent.getFullName()).isEqualTo("Updated Name");
		assertThat(updatedStudent.getEmail()).isEqualTo("updated.mail@test.com");
		assertThat(updatedStudent.getCourses()).containsOnly(newCourse);
		assertThat(oldCourse.getStudents()).doesNotContain(existingStudent);
	}
}
