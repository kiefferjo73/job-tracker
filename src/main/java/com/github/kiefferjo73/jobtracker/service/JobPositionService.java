package com.github.kiefferjo73.jobtracker.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.github.kiefferjo73.jobtracker.entity.JobPosition;
import com.github.kiefferjo73.jobtracker.repository.JobPositionRepository;

@Service
public class JobPositionService {


	private final JobPositionRepository jobPositionRepository;
	

	public JobPositionService(JobPositionRepository jobPositionRepository) {
		super();
		this.jobPositionRepository = jobPositionRepository;
	}
	
	public List<JobPosition> getAllJobPositions(){
		return jobPositionRepository.findAll();
	}
	
}
