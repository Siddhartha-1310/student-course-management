package com.example.studentcoursemanagement.service;

import com.example.studentcoursemanagement.exception.ResourceNotFoundException;
import com.example.studentcoursemanagement.model.Course;
import com.example.studentcoursemanagement.model.Student;
import com.example.studentcoursemanagement.model.StudentForm;
import com.example.studentcoursemanagement.repository.CourseRepository;
import com.example.studentcoursemanagement.repository.StudentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collections;
import java.util.List;

@Service
@Transactional(readOnly = true)
public class StudentService {

	private final StudentRepository studentRepository;
	private final CourseRepository courseRepository;

	public StudentService(StudentRepository studentRepository, CourseRepository courseRepository) {
		this.studentRepository = studentRepository;
		this.courseRepository = courseRepository;
	}

	public List<Student> getAllStudents() {
		return studentRepository.findAllWithCourses();
	}

	public List<Student> getAllStudentsForSelection() {
		return studentRepository.findAllByOrderByFullNameAsc();
	}

	public List<Student> getStudentsWithEnrolledCourses() {
		return studentRepository.findStudentsWithCoursesInnerJoin();
	}

	public long getStudentCount() {
		return studentRepository.count();
	}

	public StudentForm getStudentFormById(Long id) {
		Student student = studentRepository.findByIdWithCourses(id)
				.orElseThrow(() -> new ResourceNotFoundException("Student with id " + id + " was not found."));
		return mapToForm(student);
	}

	@Transactional
	public Student createStudent(StudentForm studentForm) {
		Student student = new Student();
		copyStudentData(student, studentForm);
		resolveCourses(studentForm.getCourseIds()).forEach(student::addCourse);
		return studentRepository.save(student);
	}

	@Transactional
	public Student updateStudent(Long id, StudentForm studentForm) {
		Student existingStudent = studentRepository.findByIdWithCourses(id)
				.orElseThrow(() -> new ResourceNotFoundException("Student with id " + id + " was not found."));

		existingStudent.clearCourses();
		copyStudentData(existingStudent, studentForm);
		resolveCourses(studentForm.getCourseIds()).forEach(existingStudent::addCourse);

		return studentRepository.save(existingStudent);
	}

	private void copyStudentData(Student student, StudentForm studentForm) {
		student.setFullName(studentForm.getFullName().trim());
		student.setEmail(studentForm.getEmail().trim());
		student.setAge(studentForm.getAge());
		student.setDepartment(studentForm.getDepartment().trim());
	}

	private List<Course> resolveCourses(List<Long> courseIds) {
		if (courseIds == null || courseIds.isEmpty()) {
			return Collections.emptyList();
		}
		return courseRepository.findAllById(courseIds);
	}

	private StudentForm mapToForm(Student student) {
		StudentForm studentForm = new StudentForm();
		studentForm.setId(student.getId());
		studentForm.setFullName(student.getFullName());
		studentForm.setEmail(student.getEmail());
		studentForm.setAge(student.getAge());
		studentForm.setDepartment(student.getDepartment());
		studentForm.setCourseIds(student.getCourses().stream().map(Course::getId).toList());
		return studentForm;
	}
}
