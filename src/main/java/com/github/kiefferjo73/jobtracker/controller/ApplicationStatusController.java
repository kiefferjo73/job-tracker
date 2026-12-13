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

import com.github.kiefferjo73.jobtracker.entity.ApplicationStatus;
import com.github.kiefferjo73.jobtracker.service.ApplicationStatusService;

@RestController
@RequestMapping("/api/application-statuses")
public class ApplicationStatusController {
	
	private final ApplicationStatusService applicationStatusService;

	public ApplicationStatusController(ApplicationStatusService applicationStatusService) {
		super();
		this.applicationStatusService = applicationStatusService;
	}
	
	@GetMapping
	public List<ApplicationStatus> getAllApplicationStatuses() {
		return applicationStatusService.getAllApplicationStatuses();
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<ApplicationStatus> getApplicationStatusById(@PathVariable Integer id) {
	    return applicationStatusService.getApplicationStatusById(id)
	        .map(ResponseEntity::ok)
	        .orElseGet(() -> ResponseEntity.notFound().build());
	}
	
	@PostMapping
	public ApplicationStatus saveApplicationStatus(@RequestBody ApplicationStatus applicationStatus) {
		return applicationStatusService.saveApplicationStatus(applicationStatus);
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<ApplicationStatus> updateApplicationStatus(@PathVariable Integer id, @RequestBody ApplicationStatus applicationStatus) {
		return applicationStatusService.updateApplicationStatus(id, applicationStatus).map(ResponseEntity::ok)
				.orElseGet(() -> ResponseEntity.notFound().build());
	}
	
	

}
