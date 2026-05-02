package com.example.studentcoursemanagement.exception;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(DataIntegrityViolationException.class)
	public String handleDataIntegrityViolation(DataIntegrityViolationException exception,
			HttpServletRequest request,
			Model model) {
		model.addAttribute("errorTitle", "Data Integrity Problem");
		model.addAttribute("errorMessage",
				"Duplicate data was found. Student email and course code must be unique.");
		model.addAttribute("path", request.getRequestURI());
		return "error";
	}

	@ExceptionHandler(ResourceNotFoundException.class)
	public String handleResourceNotFound(ResourceNotFoundException exception,
			HttpServletRequest request,
			Model model) {
		model.addAttribute("errorTitle", "Record Not Found");
		model.addAttribute("errorMessage", exception.getMessage());
		model.addAttribute("path", request.getRequestURI());
		return "error";
	}

	@ExceptionHandler(Exception.class)
	public String handleGenericException(Exception exception, HttpServletRequest request, Model model) {
		model.addAttribute("errorTitle", "Unexpected Error");
		model.addAttribute("errorMessage",
				"Something went wrong while processing the request. Please try again.");
		model.addAttribute("path", request.getRequestURI());
		return "error";
	}
}
