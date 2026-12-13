package com.github.kiefferjo73.jobtracker.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.github.kiefferjo73.jobtracker.entity.ApplicationStatusHistory;
import com.github.kiefferjo73.jobtracker.service.ApplicationStatusHistoryService;

@RestController
@RequestMapping("/api/application-status-histories")
public class ApplicationStatusHistoryController {
	
	private final ApplicationStatusHistoryService applicationStatusHistoryService;

	public ApplicationStatusHistoryController(ApplicationStatusHistoryService applicationStatusHistoryService) {
		super();
		this.applicationStatusHistoryService = applicationStatusHistoryService;
	}
	
	@GetMapping
	public List<ApplicationStatusHistory> getAllApplicationStatusHistory() {
		return applicationStatusHistoryService.getAllApplicationStatusHistories();
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<ApplicationStatusHistory> getApplicationStatusHistoryById(@PathVariable Integer id) {
	    return applicationStatusHistoryService.getApplicationStatusHistoryById(id)
	        .map(ResponseEntity::ok)
	        .orElseGet(() -> ResponseEntity.notFound().build());
	}
	
	@PostMapping
	public ApplicationStatusHistory saveApplicationStatusHistory(@RequestBody ApplicationStatusHistory applicationStatusHistory) {
		return applicationStatusHistoryService.saveApplicationStatusHistory(applicationStatusHistory);
	}
	
}
