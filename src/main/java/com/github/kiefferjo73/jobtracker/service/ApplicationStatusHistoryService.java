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
	
}
