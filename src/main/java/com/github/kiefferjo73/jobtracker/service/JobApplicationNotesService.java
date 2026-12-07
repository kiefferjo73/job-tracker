package com.github.kiefferjo73.jobtracker.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.github.kiefferjo73.jobtracker.entity.JobApplicationNotes;
import com.github.kiefferjo73.jobtracker.repository.JobApplicationNotesRepository;

@Service
public class JobApplicationNotesService {


	private final JobApplicationNotesRepository jobApplicationNotesRepository;
	

	public JobApplicationNotesService(JobApplicationNotesRepository jobApplicationNotesRepository) {
		super();
		this.jobApplicationNotesRepository = jobApplicationNotesRepository;
	}
	
	public List<JobApplicationNotes> getAllJobApplicationNotes(){
		return jobApplicationNotesRepository.findAll();
	}
	
	public Optional<JobApplicationNotes> getJobApplicationNotesById(Integer id){
		return jobApplicationNotesRepository.findById(id);
	}
	
	public JobApplicationNotes saveJobApplicationNotes(JobApplicationNotes jobApplicationNotes) {
	    return jobApplicationNotesRepository.save(jobApplicationNotes);
	}
}
