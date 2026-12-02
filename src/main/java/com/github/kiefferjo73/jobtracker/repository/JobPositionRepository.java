package com.github.kiefferjo73.jobtracker.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.github.kiefferjo73.jobtracker.entity.JobPosition;

public interface JobPositionRepository extends JpaRepository<JobPosition, Integer> {
	
	

}
