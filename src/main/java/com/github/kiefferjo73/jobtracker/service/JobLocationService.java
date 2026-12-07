package com.github.kiefferjo73.jobtracker.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.github.kiefferjo73.jobtracker.entity.JobLocation;
import com.github.kiefferjo73.jobtracker.repository.JobLocationRepository;

@Service
public class JobLocationService {


	private final JobLocationRepository jobLocationRepository;
	

	public JobLocationService(JobLocationRepository jobLocationRepository) {
		super();
		this.jobLocationRepository = jobLocationRepository;
	}
	
	public List<JobLocation> getAllJobLocations(){
		return jobLocationRepository.findAll();
	}
	
	public Optional<JobLocation> getJobLocationById(Integer id){
		return jobLocationRepository.findById(id);
	}
	
	public JobLocation saveJobLocation(JobLocation jobLocation) {
	    return jobLocationRepository.save(jobLocation);
	}
}
