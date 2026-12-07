package com.github.kiefferjo73.jobtracker.service;

import java.util.List;
import java.util.Optional;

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
	
	public Optional<EmploymentType> getEmploymentTypeById(Integer id){
		return employmentTypeRepository.findById(id);
	}
	
	public EmploymentType saveEmploymentType(EmploymentType employmentType) {
	    return employmentTypeRepository.save(employmentType);
	}
}
