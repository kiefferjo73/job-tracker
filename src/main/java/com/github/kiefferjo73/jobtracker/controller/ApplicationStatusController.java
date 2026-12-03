package com.github.kiefferjo73.jobtracker.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.github.kiefferjo73.jobtracker.entity.ApplicationStatus;
import com.github.kiefferjo73.jobtracker.service.ApplicationStatusService;

@RestController
public class ApplicationStatusController {
	
	private final ApplicationStatusService applicationStatusService;

	public ApplicationStatusController(ApplicationStatusService applicationStatusService) {
		super();
		this.applicationStatusService = applicationStatusService;
	}
	
	@GetMapping("/api/application-statuses")
	public List<ApplicationStatus> getAllApplicationStatuses() {
		return applicationStatusService.getAllApplicationStatuses();
	}

}
