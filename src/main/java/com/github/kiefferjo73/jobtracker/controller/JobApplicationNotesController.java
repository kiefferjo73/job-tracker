package com.github.kiefferjo73.jobtracker.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.github.kiefferjo73.jobtracker.entity.JobApplicationNotes;
import com.github.kiefferjo73.jobtracker.service.JobApplicationNotesService;

@RestController
@RequestMapping("/api/job-application-notes")
public class JobApplicationNotesController {
	
	private final JobApplicationNotesService jobApplicationNotesService;

	public JobApplicationNotesController(JobApplicationNotesService jobApplicationNotesService) {
		super();
		this.jobApplicationNotesService = jobApplicationNotesService;
	}
	
	@GetMapping
	public List<JobApplicationNotes> getAllobApplicationNotes() {
		return jobApplicationNotesService.getAllJobApplicationNotes();
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<JobApplicationNotes> getJobApplicationNotesById(@PathVariable Integer id) {
	    return jobApplicationNotesService.getJobApplicationNotesById(id)
	        .map(ResponseEntity::ok)
	        .orElseGet(() -> ResponseEntity.notFound().build());
	}
	
	@PostMapping
	public JobApplicationNotes saveJobApplicationNotes(@RequestBody JobApplicationNotes jobApplicationNotes) {
		return jobApplicationNotesService.saveJobApplicationNotes(jobApplicationNotes);
	}
}
