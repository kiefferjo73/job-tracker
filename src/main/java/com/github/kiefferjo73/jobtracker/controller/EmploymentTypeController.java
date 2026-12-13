package com.github.kiefferjo73.jobtracker.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.github.kiefferjo73.jobtracker.entity.EmploymentType;
import com.github.kiefferjo73.jobtracker.service.EmploymentTypeService;

@RestController
@RequestMapping("/api/employment-types")
public class EmploymentTypeController {

	private final EmploymentTypeService employmentTypeService;

	public EmploymentTypeController(EmploymentTypeService employmentTypeService) {
		super();
		this.employmentTypeService = employmentTypeService;
	}

	@GetMapping
	public List<EmploymentType> getAllEmploymentTypes() {
		return employmentTypeService.getAllEmploymentTypes();
	}

	@GetMapping("/{id}")
	public ResponseEntity<EmploymentType> getEmploymentTypeById(@PathVariable Integer id) {
		return employmentTypeService.getEmploymentTypeById(id).map(ResponseEntity::ok)
				.orElseGet(() -> ResponseEntity.notFound().build());
	}

	@PostMapping
	public EmploymentType saveEmploymentType(@RequestBody EmploymentType employmentType) {
		return employmentTypeService.saveEmploymentType(employmentType);
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<EmploymentType> updateEmploymentType(@PathVariable Integer id, @RequestBody EmploymentType employmentType) {
		return employmentTypeService.updateEmploymentType(id, employmentType).map(ResponseEntity::ok)
				.orElseGet(() -> ResponseEntity.notFound().build());
	}
	
}
