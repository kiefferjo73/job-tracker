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

import com.github.kiefferjo73.jobtracker.entity.WorkArrangement;
import com.github.kiefferjo73.jobtracker.service.WorkArrangementService;

@RestController
@RequestMapping("/api/work-arrangements")
public class WorkArrangementController {
	
	private final WorkArrangementService workArrangementService;

	public WorkArrangementController(WorkArrangementService workArrangementService) {
		super();
		this.workArrangementService = workArrangementService;
	}
	
	@GetMapping
	public List<WorkArrangement> getAllWorkArrangements() {
		return workArrangementService.getAllWorkArrangements();
	}

	@GetMapping("/{id}")
	public ResponseEntity<WorkArrangement> getWorkArrangementById(@PathVariable Integer id) {
	    return workArrangementService.getWorkArrangementById(id)
	        .map(ResponseEntity::ok)
	        .orElseGet(() -> ResponseEntity.notFound().build());
	}
	
	@PostMapping
	public WorkArrangement saveWorkArrangement	(@RequestBody WorkArrangement workArrangement) {
		return workArrangementService.saveWorkArrangement(workArrangement);
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<WorkArrangement> updateWorkArrangement(@PathVariable Integer id, @RequestBody WorkArrangement workArrangement) {
		return workArrangementService.updateWorkArrangement(id, workArrangement).map(ResponseEntity::ok)
				.orElseGet(() -> ResponseEntity.notFound().build());
	}

}
