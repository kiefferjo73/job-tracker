package com.github.kiefferjo73.jobtracker.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.github.kiefferjo73.jobtracker.entity.Company;
import com.github.kiefferjo73.jobtracker.service.CompanyService;

@RestController
public class CompanyController {
	
	private final CompanyService companyService;

	public CompanyController(CompanyService companyService) {
		super();
		this.companyService = companyService;
	}
	
	@GetMapping("/api/companies")
	public List<Company> getAllCompanies() {
		return companyService.getAllCompanies();
	}

}
