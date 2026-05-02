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
class StudentRepositoryTest {

	@Autowired
	private StudentRepository studentRepository;

	@Autowired
	private CourseRepository courseRepository;

	@Test
	void findStudentsWithCoursesInnerJoin_shouldReturnOnlyEnrolledStudents() {
		Course dataStructures = new Course();
		dataStructures.setTitle("Data Structures");
		dataStructures.setCourseCode("CSE-401");
		dataStructures.setCredits(4);
		dataStructures.setInstructorName("Dr. S. Kulkarni");
		courseRepository.save(dataStructures);

		Course javaCourse = new Course();
		javaCourse.setTitle("Java Programming");
		javaCourse.setCourseCode("CSE-402");
		javaCourse.setCredits(3);
		javaCourse.setInstructorName("Dr. P. Nair");
		courseRepository.save(javaCourse);

		Student enrolledStudent = new Student();
		enrolledStudent.setFullName("Ananya Sharma");
		enrolledStudent.setEmail("ananya.sharma@test.com");
		enrolledStudent.setAge(20);
		enrolledStudent.setDepartment("Computer Science");
		enrolledStudent.addCourse(dataStructures);
		enrolledStudent.addCourse(javaCourse);
		studentRepository.saveAndFlush(enrolledStudent);

		Student notEnrolledStudent = new Student();
		notEnrolledStudent.setFullName("Bharat Jain");
		notEnrolledStudent.setEmail("bharat.jain@test.com");
		notEnrolledStudent.setAge(21);
		notEnrolledStudent.setDepartment("Electronics");
		studentRepository.saveAndFlush(notEnrolledStudent);

		List<Student> joinedStudents = studentRepository.findStudentsWithCoursesInnerJoin();

		assertThat(joinedStudents).extracting(Student::getEmail)
				.contains("ananya.sharma@test.com")
				.doesNotContain("bharat.jain@test.com");
		assertThat(joinedStudents.get(0).getCourses()).hasSize(2);
	}

	@Test
	void findByIdWithCourses_shouldFetchCourseCollection() {
		Course networks = new Course();
		networks.setTitle("Computer Networks");
		networks.setCourseCode("CSE-403");
		networks.setCredits(4);
		networks.setInstructorName("Dr. R. Thomas");
		courseRepository.save(networks);

		Student student = new Student();
		student.setFullName("Keshav Rao");
		student.setEmail("keshav.rao@test.com");
		student.setAge(22);
		student.setDepartment("Information Technology");
		student.addCourse(networks);
		Student savedStudent = studentRepository.saveAndFlush(student);

		Optional<Student> fetchedStudent = studentRepository.findByIdWithCourses(savedStudent.getId());

		assertThat(fetchedStudent).isPresent();
		assertThat(fetchedStudent.get().getCourses()).extracting(Course::getCourseCode).contains("CSE-403");
	}
}
