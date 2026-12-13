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

import com.github.kiefferjo73.jobtracker.entity.JobLocation;
import com.github.kiefferjo73.jobtracker.service.JobLocationService;

@RestController
@RequestMapping("/api/job-locations")
public class JobLocationController {
	
	private final JobLocationService jobLocationService;

	public JobLocationController(JobLocationService jobLocationService) {
		super();
		this.jobLocationService = jobLocationService;
	}
	
	@GetMapping
	public List<JobLocation> getAllJobLocations() {
		return jobLocationService.getAllJobLocations();
	}

	@GetMapping("/{id}")
	public ResponseEntity<JobLocation> getJobLocationNotesById(@PathVariable Integer id) {
	    return jobLocationService.getJobLocationById(id)
	        .map(ResponseEntity::ok)
	        .orElseGet(() -> ResponseEntity.notFound().build());
	}
	
	@PostMapping
	public JobLocation saveJobLocation(@RequestBody JobLocation jobLocation) {
		return jobLocationService.saveJobLocation(jobLocation);
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<JobLocation> updateJobLocation(@PathVariable Integer id, @RequestBody JobLocation jobLocation) {
		return jobLocationService.updateJobLocation(id, jobLocation).map(ResponseEntity::ok)
				.orElseGet(() -> ResponseEntity.notFound().build());
	}
	
}
