package com.github.kiefferjo73.jobtracker.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.github.kiefferjo73.jobtracker.entity.WorkArrangement;
import com.github.kiefferjo73.jobtracker.repository.WorkArrangementRepository;

@Service
public class WorkArrangementService {


	private final WorkArrangementRepository workArrangementRepository;
	

	public WorkArrangementService(WorkArrangementRepository workArrangementRepository) {
		super();
		this.workArrangementRepository = workArrangementRepository;
	}
	
	public List<WorkArrangement> getAllWorkArrangements(){
		return workArrangementRepository.findAll();
	}
	
	public Optional<WorkArrangement> getWorkArrangementById(Integer id){
		return workArrangementRepository.findById(id);
	}
	
	public WorkArrangement saveWorkArrangement(WorkArrangement workArrangement) {
	    return workArrangementRepository.save(workArrangement);
	}
}
