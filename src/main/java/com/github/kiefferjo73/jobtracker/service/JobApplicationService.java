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
	
	public Optional<JobApplication> updateJobApplication(Integer id, JobApplication newJobApplication) {

	    Optional<JobApplication> jobApplication = jobApplicationRepository.findById(id);

	    if (jobApplication.isEmpty()) {
	        return jobApplication;
	    }

	    JobApplication existingJobApplication = jobApplication.get();

	    existingJobApplication.setCompany(newJobApplication.getCompany());
	    existingJobApplication.setJobPosition(newJobApplication.getJobPosition());
	    existingJobApplication.setJobLocation(newJobApplication.getJobLocation());
	    existingJobApplication.setWorkArrangement(newJobApplication.getWorkArrangement());
	    existingJobApplication.setEmploymentType(newJobApplication.getEmploymentType());
	    existingJobApplication.setResume(newJobApplication.getResume());
	    existingJobApplication.setAdvertisedMinPay(newJobApplication.getAdvertisedMinPay());
	    existingJobApplication.setAdvertisedMaxPay(newJobApplication.getAdvertisedMaxPay());
	    existingJobApplication.setAdvertisedDate(newJobApplication.getAdvertisedDate());
	    existingJobApplication.setUrl(newJobApplication.getUrl());
	    existingJobApplication.setDescription(newJobApplication.getDescription());

	    return Optional.of(jobApplicationRepository.save(existingJobApplication));
	}
}
