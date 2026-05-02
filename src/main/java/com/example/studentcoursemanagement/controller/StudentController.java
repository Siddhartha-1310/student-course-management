package com.example.studentcoursemanagement.controller;

import com.example.studentcoursemanagement.model.StudentForm;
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
public class StudentController {

	private final StudentService studentService;
	private final CourseService courseService;

	public StudentController(StudentService studentService, CourseService courseService) {
		this.studentService = studentService;
		this.courseService = courseService;
	}

	@GetMapping("/students/add")
	public String showStudentForm(Model model) {
		prepareStudentForm(model, new StudentForm());
		return "add-student";
	}

	@PostMapping("/students/save")
	public String saveStudent(@Valid @ModelAttribute("studentForm") StudentForm studentForm,
			BindingResult bindingResult,
			Model model,
			RedirectAttributes redirectAttributes) {
		if (bindingResult.hasErrors()) {
			prepareStudentForm(model, studentForm);
			return "add-student";
		}

		studentService.createStudent(studentForm);
		redirectAttributes.addFlashAttribute("successMessage", "Student created successfully.");
		return "redirect:/list";
	}

	@GetMapping("/students/edit/{id}")
	public String showEditStudentForm(@PathVariable Long id, Model model) {
		prepareStudentForm(model, studentService.getStudentFormById(id));
		model.addAttribute("formType", "student");
		return "edit";
	}

	@PostMapping("/students/update/{id}")
	public String updateStudent(@PathVariable Long id,
			@Valid @ModelAttribute("studentForm") StudentForm studentForm,
			BindingResult bindingResult,
			Model model,
			RedirectAttributes redirectAttributes) {
		studentForm.setId(id);

		if (bindingResult.hasErrors()) {
			prepareStudentForm(model, studentForm);
			model.addAttribute("formType", "student");
			return "edit";
		}

		studentService.updateStudent(id, studentForm);
		redirectAttributes.addFlashAttribute("successMessage", "Student updated successfully.");
		return "redirect:/list";
	}

	private void prepareStudentForm(Model model, StudentForm studentForm) {
		model.addAttribute("studentForm", studentForm);
		model.addAttribute("courses", courseService.getAllCoursesForSelection());
	}
}
