package com.github.kiefferjo73.jobtracker.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.github.kiefferjo73.jobtracker.entity.JobApplication;
import com.github.kiefferjo73.jobtracker.service.JobApplicationService;

@RestController
public class JobApplicationController {
	
	private final JobApplicationService jobApplicationService;

	public JobApplicationController(JobApplicationService jobApplicationService) {
		super();
		this.jobApplicationService = jobApplicationService;
	}
	
	@GetMapping("/api/job-applications")
	public List<JobApplication> getAllobApplications() {
		return jobApplicationService.getAllJobApplications();
	}

}
