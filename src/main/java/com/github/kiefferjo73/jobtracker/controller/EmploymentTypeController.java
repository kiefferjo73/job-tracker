package com.github.kiefferjo73.jobtracker.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.github.kiefferjo73.jobtracker.entity.EmploymentType;
import com.github.kiefferjo73.jobtracker.service.EmploymentTypeService;

@RestController
public class EmploymentTypeController {
	
	private final EmploymentTypeService employmentTypeService;

	public EmploymentTypeController(EmploymentTypeService employmentTypeService) {
		super();
		this.employmentTypeService = employmentTypeService;
	}
	
	@GetMapping("/api/employment-types")
	public List<EmploymentType> getAllEmploymentTypes() {
		return employmentTypeService.getAllEmploymentTypes();
	}

}
