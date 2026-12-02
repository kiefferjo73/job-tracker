package com.github.kiefferjo73.jobtracker.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.github.kiefferjo73.jobtracker.entity.ApplicationStatus;

public interface ApplicationStatusRepository extends JpaRepository<ApplicationStatus, Integer> {
	
	

}
