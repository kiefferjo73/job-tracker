package com.github.kiefferjo73.jobtracker.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.github.kiefferjo73.jobtracker.entity.JobLocation;
import com.github.kiefferjo73.jobtracker.service.JobLocationService;

@RestController
public class JobLocationController {
	
	private final JobLocationService jobLocationService;

	public JobLocationController(JobLocationService jobLocationService) {
		super();
		this.jobLocationService = jobLocationService;
	}
	
	@GetMapping("/api/job-locations")
	public List<JobLocation> getAllobLocations() {
		return jobLocationService.getAllJobLocations();
	}

}
