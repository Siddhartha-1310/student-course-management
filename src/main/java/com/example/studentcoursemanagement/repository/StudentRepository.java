package com.example.studentcoursemanagement.repository;

import com.example.studentcoursemanagement.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface StudentRepository extends JpaRepository<Student, Long> {

	List<Student> findAllByOrderByFullNameAsc();

	@Query("select distinct s from Student s left join fetch s.courses order by s.fullName asc")
	List<Student> findAllWithCourses();

	@Query("select distinct s from Student s inner join fetch s.courses order by s.fullName asc")
	List<Student> findStudentsWithCoursesInnerJoin();

	@Query("select distinct s from Student s left join fetch s.courses where s.id = :id")
	Optional<Student> findByIdWithCourses(@Param("id") Long id);
}
