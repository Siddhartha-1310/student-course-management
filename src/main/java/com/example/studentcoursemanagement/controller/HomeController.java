package com.example.studentcoursemanagement.controller;

import com.example.studentcoursemanagement.service.CourseService;
import com.example.studentcoursemanagement.service.StudentService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

	private final StudentService studentService;
	private final CourseService courseService;

	public HomeController(StudentService studentService, CourseService courseService) {
		this.studentService = studentService;
		this.courseService = courseService;
	}

	@GetMapping("/")
	public String showHomePage(Model model) {
		model.addAttribute("studentCount", studentService.getStudentCount());
		model.addAttribute("courseCount", courseService.getCourseCount());
		model.addAttribute("enrolledStudentCount", studentService.getStudentsWithEnrolledCourses().size());
		return "index";
	}

	@GetMapping("/list")
	public String showListPage(Model model) {
		model.addAttribute("students", studentService.getAllStudents());
		model.addAttribute("courses", courseService.getAllCourses());
		model.addAttribute("joinedStudents", studentService.getStudentsWithEnrolledCourses());
		return "list";
	}
}
