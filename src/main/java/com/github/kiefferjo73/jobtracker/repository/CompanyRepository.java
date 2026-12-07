package com.github.kiefferjo73.jobtracker.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.github.kiefferjo73.jobtracker.entity.Company;

public interface CompanyRepository extends JpaRepository<Company, Integer> {
	
	

}
