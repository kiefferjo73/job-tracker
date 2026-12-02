package com.github.kiefferjo73.jobtracker.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.github.kiefferjo73.jobtracker.entity.EmploymentType;
import com.github.kiefferjo73.jobtracker.repository.EmploymentTypeRepository;

@Service
public class EmploymentTypeService {


	private final EmploymentTypeRepository employmentTypeRepository;
	

	public EmploymentTypeService(EmploymentTypeRepository employmentTypeRepository) {
		super();
		this.employmentTypeRepository = employmentTypeRepository;
	}
	
	public List<EmploymentType> getAllEmploymentTypes(){
		return employmentTypeRepository.findAll();
	}
	
}
