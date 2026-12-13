package com.github.kiefferjo73.jobtracker.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.github.kiefferjo73.jobtracker.entity.JobPosition;
import com.github.kiefferjo73.jobtracker.service.JobPositionService;

@RestController
@RequestMapping("/api/job-positions")
public class JobPositionController {
	
	private final JobPositionService jobPositionService;

	public JobPositionController(JobPositionService jobPositionService) {
		super();
		this.jobPositionService = jobPositionService;
	}
	
	@GetMapping
	public List<JobPosition> getAllJobPositions() {
		return jobPositionService.getAllJobPositions();
	}

	@GetMapping("/{id}")
	public ResponseEntity<JobPosition> getJobPositionNotesById(@PathVariable Integer id) {
	    return jobPositionService.getJobPositionById(id)
	        .map(ResponseEntity::ok)
	        .orElseGet(() -> ResponseEntity.notFound().build());
	}
	
	@PostMapping
	public JobPosition saveJobPosition(@RequestBody JobPosition jobPosition) {
		return jobPositionService.saveJobPosition(jobPosition);
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<JobPosition> updateJobPosition(@PathVariable Integer id, @RequestBody JobPosition jobPosition) {
		return jobPositionService.updateJobPosition(id, jobPosition).map(ResponseEntity::ok)
				.orElseGet(() -> ResponseEntity.notFound().build());
	}

}
