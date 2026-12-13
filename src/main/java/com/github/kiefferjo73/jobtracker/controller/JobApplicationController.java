package com.github.kiefferjo73.jobtracker.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.github.kiefferjo73.jobtracker.entity.JobApplication;
import com.github.kiefferjo73.jobtracker.service.JobApplicationService;

@RestController
@RequestMapping("/api/job-applications")
public class JobApplicationController {
	
	private final JobApplicationService jobApplicationService;

	public JobApplicationController(JobApplicationService jobApplicationService) {
		super();
		this.jobApplicationService = jobApplicationService;
	}
	
	@GetMapping
	public List<JobApplication> getAllobApplications() {
		return jobApplicationService.getAllJobApplications();
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<JobApplication> getJobApplicationById(@PathVariable Integer id) {
	    return jobApplicationService.getJobApplicationById(id)
	        .map(ResponseEntity::ok)
	        .orElseGet(() -> ResponseEntity.notFound().build());
	}
	
	@PostMapping
	public JobApplication saveJobApplication(@RequestBody JobApplication jobApplication) {
		return jobApplicationService.saveJobApplication(jobApplication);
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<JobApplication> updateJobApplication(@PathVariable Integer id, @RequestBody JobApplication jobApplication) {
		return jobApplicationService.updateJobApplication(id, jobApplication).map(ResponseEntity::ok)
				.orElseGet(() -> ResponseEntity.notFound().build());
	}
}

