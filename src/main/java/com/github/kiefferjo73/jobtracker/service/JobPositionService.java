package com.github.kiefferjo73.jobtracker.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.github.kiefferjo73.jobtracker.entity.JobPosition;
import com.github.kiefferjo73.jobtracker.repository.JobPositionRepository;

@Service
public class JobPositionService {


	private final JobPositionRepository jobPositionRepository;
	

	public JobPositionService(JobPositionRepository jobPositionRepository) {
		super();
		this.jobPositionRepository = jobPositionRepository;
	}
	
	public List<JobPosition> getAllJobPositions(){
		return jobPositionRepository.findAll();
	}
	
	public Optional<JobPosition> getJobPositionById(Integer id){
		return jobPositionRepository.findById(id);
	}
	
	public JobPosition saveJobPosition(JobPosition jobPosition) {
	    return jobPositionRepository.save(jobPosition);
	}
	
	public Optional<JobPosition> updateJobPosition(Integer id, JobPosition newJobPosition) {

	    Optional<JobPosition> jobPosition = jobPositionRepository.findById(id);

	    if (jobPosition.isEmpty()) {
	        return jobPosition;
	    }

	    JobPosition existingJobPosition = jobPosition.get();

	    existingJobPosition.setTitle(newJobPosition.getTitle());

	    return Optional.of(jobPositionRepository.save(existingJobPosition));
	}

}
