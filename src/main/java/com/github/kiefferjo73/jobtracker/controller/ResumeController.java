package com.github.kiefferjo73.jobtracker.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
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


}
