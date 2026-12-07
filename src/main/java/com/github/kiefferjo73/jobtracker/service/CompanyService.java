package com.github.kiefferjo73.jobtracker.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.github.kiefferjo73.jobtracker.entity.Company;
import com.github.kiefferjo73.jobtracker.repository.CompanyRepository;

@Service
public class CompanyService {


	private final CompanyRepository companyRepository;
	

	public CompanyService(CompanyRepository companyRepository) {
		super();
		this.companyRepository = companyRepository;
	}
	
	public List<Company> getAllCompanies(){
		return companyRepository.findAll();
	}
	
	public Optional<Company> getCompanyById(Integer id){
		return companyRepository.findById(id);
	}
	
	public Company saveCompany(Company company) {
	    return companyRepository.save(company);
	}
}
