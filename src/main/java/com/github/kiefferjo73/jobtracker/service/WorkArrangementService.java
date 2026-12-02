package com.github.kiefferjo73.jobtracker.service;

import java.util.List;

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
	
}
