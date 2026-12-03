package com.github.kiefferjo73.jobtracker.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.github.kiefferjo73.jobtracker.entity.WorkArrangement;
import com.github.kiefferjo73.jobtracker.service.WorkArrangementService;

@RestController
public class WorkArrangementController {
	
	private final WorkArrangementService workArrangementService;

	public WorkArrangementController(WorkArrangementService workArrangementService) {
		super();
		this.workArrangementService = workArrangementService;
	}
	
	@GetMapping("/api/work-arrangements")
	public List<WorkArrangement> getAllWorkArrangements() {
		return workArrangementService.getAllWorkArrangements();
	}

}
