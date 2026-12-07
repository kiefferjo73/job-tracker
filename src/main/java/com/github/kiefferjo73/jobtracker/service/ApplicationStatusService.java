package com.github.kiefferjo73.jobtracker.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.github.kiefferjo73.jobtracker.entity.ApplicationStatus;
import com.github.kiefferjo73.jobtracker.repository.ApplicationStatusRepository;

@Service
public class ApplicationStatusService {


	private final ApplicationStatusRepository applicationStatusRepository;
	

	public ApplicationStatusService(ApplicationStatusRepository applicationStatusRepository) {
		super();
		this.applicationStatusRepository = applicationStatusRepository;
	}
	
	public List<ApplicationStatus> getAllApplicationStatuses(){
		return applicationStatusRepository.findAll();
	}
	
	public Optional<ApplicationStatus> getApplicationStatusById(Integer id){
		return applicationStatusRepository.findById(id);
	}
	
	public ApplicationStatus saveApplicationStatus(ApplicationStatus applicationStatus) {
	    return applicationStatusRepository.save(applicationStatus);
	}
}
