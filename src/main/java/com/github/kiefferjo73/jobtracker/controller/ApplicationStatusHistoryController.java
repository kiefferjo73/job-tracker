package com.github.kiefferjo73.jobtracker.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.github.kiefferjo73.jobtracker.entity.ApplicationStatusHistory;
import com.github.kiefferjo73.jobtracker.service.ApplicationStatusHistoryService;

@RestController
public class ApplicationStatusHistoryController {
	
	private final ApplicationStatusHistoryService applicationStatusHistoryService;

	public ApplicationStatusHistoryController(ApplicationStatusHistoryService applicationStatusHistoryService) {
		super();
		this.applicationStatusHistoryService = applicationStatusHistoryService;
	}
	
	@GetMapping("/api/application-status-histories")
	public List<ApplicationStatusHistory> getAllApplicationStatusHistory() {
		return applicationStatusHistoryService.getAllApplicationStatusHistories();
	}

}
