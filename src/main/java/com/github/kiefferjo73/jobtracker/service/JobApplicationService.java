package com.github.kiefferjo73.jobtracker.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.github.kiefferjo73.jobtracker.entity.JobApplication;
import com.github.kiefferjo73.jobtracker.repository.JobApplicationRepository;

@Service
public class JobApplicationService {


	private final JobApplicationRepository jobApplicationRepository;
	

	public JobApplicationService(JobApplicationRepository jobApplicationRepository) {
		super();
		this.jobApplicationRepository = jobApplicationRepository;
	}
	
	public List<JobApplication> getAllJobApplications(){
		return jobApplicationRepository.findAll();
	}
	
	public Optional<JobApplication> getJobApplicationById(Integer id){
		return jobApplicationRepository.findById(id);
	}
	
	public JobApplication saveJobApplication(JobApplication jobApplication) {
	    return jobApplicationRepository.save(jobApplication);
	}
}
