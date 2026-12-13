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
	
	public Optional<JobLocation> updateJobLocation(Integer id, JobLocation newJobLocation) {

	    Optional<JobLocation> jobLocation = jobLocationRepository.findById(id);

	    if (jobLocation.isEmpty()) {
	        return jobLocation;
	    }

	    JobLocation existingJobLocation = jobLocation.get();

	    existingJobLocation.setCity(newJobLocation.getCity());
	    existingJobLocation.setState(newJobLocation.getState());
	    existingJobLocation.setCountry(newJobLocation.getCountry());

	    return Optional.of(jobLocationRepository.save(existingJobLocation));
	}
}
