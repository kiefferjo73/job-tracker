package com.github.kiefferjo73.jobtracker.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.github.kiefferjo73.jobtracker.entity.JobPosition;
import com.github.kiefferjo73.jobtracker.service.JobPositionService;

@RestController
public class JobPositionController {
	
	private final JobPositionService jobPositionService;

	public JobPositionController(JobPositionService jobPositionService) {
		super();
		this.jobPositionService = jobPositionService;
	}
	
	@GetMapping("/api/job-positions")
	public List<JobPosition> getAllJobPositions() {
		return jobPositionService.getAllJobPositions();
	}

}
