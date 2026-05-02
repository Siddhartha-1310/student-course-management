package com.example.studentcoursemanagement.repository;

import com.example.studentcoursemanagement.model.Course;
import com.example.studentcoursemanagement.model.Student;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest(properties = {
		"spring.jpa.hibernate.ddl-auto=create-drop",
		"spring.sql.init.mode=never"
})
class CourseRepositoryTest {

	@Autowired
	private CourseRepository courseRepository;

	@Autowired
	private StudentRepository studentRepository;

	@Test
	void findAllWithStudents_shouldLoadStudentAssociations() {
		Course course = new Course();
		course.setTitle("Machine Learning");
		course.setCourseCode("CSE-501");
		course.setCredits(4);
		course.setInstructorName("Dr. K. Iyer");
		courseRepository.save(course);

		Student student = new Student();
		student.setFullName("Ira Fernandes");
		student.setEmail("ira.fernandes@test.com");
		student.setAge(21);
		student.setDepartment("Computer Science");
		student.addCourse(course);
		studentRepository.saveAndFlush(student);

		List<Course> courses = courseRepository.findAllWithStudents();

		assertThat(courses).extracting(Course::getCourseCode).contains("CSE-501");
		assertThat(courses.stream()
				.filter(savedCourse -> "CSE-501".equals(savedCourse.getCourseCode()))
				.findFirst()
				.orElseThrow()
				.getStudents())
				.extracting(Student::getEmail)
				.contains("ira.fernandes@test.com");
	}

	@Test
	void findByIdWithStudents_shouldReturnCourseWithStudentList() {
		Course course = new Course();
		course.setTitle("Cloud Computing");
		course.setCourseCode("CSE-502");
		course.setCredits(3);
		course.setInstructorName("Dr. V. Singh");
		courseRepository.save(course);

		Student student = new Student();
		student.setFullName("Mohan Das");
		student.setEmail("mohan.das@test.com");
		student.setAge(22);
		student.setDepartment("Information Technology");
		student.addCourse(course);
		studentRepository.saveAndFlush(student);

		Optional<Course> fetchedCourse = courseRepository.findByIdWithStudents(course.getId());

		assertThat(fetchedCourse).isPresent();
		assertThat(fetchedCourse.get().getStudents()).extracting(Student::getFullName).contains("Mohan Das");
	}
}
