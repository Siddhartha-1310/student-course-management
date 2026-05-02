package com.example.studentcoursemanagement.controller;

import com.example.studentcoursemanagement.model.CourseForm;
import com.example.studentcoursemanagement.service.CourseService;
import com.example.studentcoursemanagement.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class CourseController {

	private final CourseService courseService;
	private final StudentService studentService;

	public CourseController(CourseService courseService, StudentService studentService) {
		this.courseService = courseService;
		this.studentService = studentService;
	}

	@GetMapping("/courses/add")
	public String showCourseForm(Model model) {
		prepareCourseForm(model, new CourseForm());
		return "add-course";
	}

	@PostMapping("/courses/save")
	public String saveCourse(@Valid @ModelAttribute("courseForm") CourseForm courseForm,
			BindingResult bindingResult,
			Model model,
			RedirectAttributes redirectAttributes) {
		if (bindingResult.hasErrors()) {
			prepareCourseForm(model, courseForm);
			return "add-course";
		}

		courseService.createCourse(courseForm);
		redirectAttributes.addFlashAttribute("successMessage", "Course created successfully.");
		return "redirect:/list";
	}

	@GetMapping("/courses/edit/{id}")
	public String showEditCourseForm(@PathVariable Long id, Model model) {
		prepareCourseForm(model, courseService.getCourseFormById(id));
		model.addAttribute("formType", "course");
		return "edit";
	}

	@PostMapping("/courses/update/{id}")
	public String updateCourse(@PathVariable Long id,
			@Valid @ModelAttribute("courseForm") CourseForm courseForm,
			BindingResult bindingResult,
			Model model,
			RedirectAttributes redirectAttributes) {
		courseForm.setId(id);

		if (bindingResult.hasErrors()) {
			prepareCourseForm(model, courseForm);
			model.addAttribute("formType", "course");
			return "edit";
		}

		courseService.updateCourse(id, courseForm);
		redirectAttributes.addFlashAttribute("successMessage", "Course updated successfully.");
		return "redirect:/list";
	}

	private void prepareCourseForm(Model model, CourseForm courseForm) {
		model.addAttribute("courseForm", courseForm);
		model.addAttribute("students", studentService.getAllStudentsForSelection());
	}
}
