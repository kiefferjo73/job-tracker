package com.github.kiefferjo73.jobtracker.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.github.kiefferjo73.jobtracker.entity.JobApplicationNotes;
import com.github.kiefferjo73.jobtracker.service.JobApplicationNotesService;

@RestController
public class JobApplicationNotesController {
	
	private final JobApplicationNotesService jobApplicationNotesService;

	public JobApplicationNotesController(JobApplicationNotesService jobApplicationNotesService) {
		super();
		this.jobApplicationNotesService = jobApplicationNotesService;
	}
	
	@GetMapping("/api/job-application-notes")
	public List<JobApplicationNotes> getAllobApplicationNotes() {
		return jobApplicationNotesService.getAllJobApplicationNotes();
	}

}
