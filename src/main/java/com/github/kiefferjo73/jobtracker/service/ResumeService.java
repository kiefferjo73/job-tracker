package com.github.kiefferjo73.jobtracker.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.github.kiefferjo73.jobtracker.entity.Resume;
import com.github.kiefferjo73.jobtracker.repository.ResumeRepository;

@Service
public class ResumeService {


	private final ResumeRepository resumeRepository;
	

	public ResumeService(ResumeRepository resumeRepository) {
		super();
		this.resumeRepository = resumeRepository;
	}
	
	public List<Resume> getAllResumes(){
		return resumeRepository.findAll();
	}
	
	public Optional<Resume> getResumeById(Integer id){
		return resumeRepository.findById(id);
	}
	
	public Resume saveResume(Resume resume) {
	    return resumeRepository.save(resume);
	}
	
}
