package com.github.kiefferjo73.jobtracker.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.github.kiefferjo73.jobtracker.entity.ApplicationStatusHistory;
import com.github.kiefferjo73.jobtracker.repository.ApplicationStatusHistoryRepository;

@Service
public class ApplicationStatusHistoryService {


	private final ApplicationStatusHistoryRepository applicationStatusHistoryRepository;
	

	public ApplicationStatusHistoryService(ApplicationStatusHistoryRepository applicationStatusHistoryRepository) {
		super();
		this.applicationStatusHistoryRepository = applicationStatusHistoryRepository;
	}
	
	public List<ApplicationStatusHistory> getAllApplicationStatusHistories(){
		return applicationStatusHistoryRepository.findAll();
	}
	
	public Optional<ApplicationStatusHistory> getApplicationStatusHistoryById(Integer id){
		return applicationStatusHistoryRepository.findById(id);
	}
	
	public ApplicationStatusHistory saveApplicationStatusHistory(ApplicationStatusHistory applicationStatusHistory) {
	    return applicationStatusHistoryRepository.save(applicationStatusHistory);
	}
	
//	public Optional<ApplicationStatusHistory> updateApplicationStatusHistory(Integer id, ApplicationStatusHistory newApplicationStatusHistory) {
//
//	    Optional<ApplicationStatusHistory> applicationStatusHistory = applicationStatusHistoryRepository.findById(id);
//
//	    if (applicationStatusHistory.isEmpty()) {
//	        return applicationStatusHistory;
//	    }
//
//	    ApplicationStatusHistory existingApplicationStatusHistory = applicationStatusHistory.get();
//
//	    existingApplicationStatusHistory.setJobApplication(newApplicationStatusHistory.getJobApplication());
//	    existingApplicationStatusHistory.setApplicationStatus(newApplicationStatusHistory.getApplicationStatus());
//	    existingApplicationStatusHistory.setStatusDate(newApplicationStatusHistory.getStatusDate());
//
//	    return Optional.of(applicationStatusHistoryRepository.save(existingApplicationStatusHistory));
//	   
//	}
}
