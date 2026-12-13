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

import com.github.kiefferjo73.jobtracker.entity.Resume;
import com.github.kiefferjo73.jobtracker.service.ResumeService;

@RestController
@RequestMapping("/api/resumes")
public class ResumeController {
	
	private final ResumeService resumeService;

	public ResumeController(ResumeService resumeService) {
		super();
		this.resumeService = resumeService;
	}
	
	@GetMapping
	public List<Resume> getAllResumes() {
		return resumeService.getAllResumes();
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<Resume> getResumeById(@PathVariable Integer id) {
	    return resumeService.getResumeById(id)
	        .map(ResponseEntity::ok)
	        .orElseGet(() -> ResponseEntity.notFound().build());
	}
	
	@PostMapping
	public Resume saveResume(@RequestBody Resume resume) {
		return resumeService.saveResume(resume);
	}

	@PutMapping("/{id}")
	public ResponseEntity<Resume> updateResume(@PathVariable Integer id, @RequestBody Resume resume) {
		return resumeService.updateResume(id, resume).map(ResponseEntity::ok)
				.orElseGet(() -> ResponseEntity.notFound().build());
	}
	

}
