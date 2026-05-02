package com.example.studentcoursemanagement.repository;

import com.example.studentcoursemanagement.model.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface CourseRepository extends JpaRepository<Course, Long> {

	List<Course> findAllByOrderByTitleAsc();

	@Query("select distinct c from Course c left join fetch c.students order by c.title asc")
	List<Course> findAllWithStudents();

	@Query("select distinct c from Course c left join fetch c.students where c.id = :id")
	Optional<Course> findByIdWithStudents(@Param("id") Long id);
}
