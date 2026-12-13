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
	
	
	
	
	public Optional<WorkArrangement> updateWorkArrangement(Integer id, WorkArrangement newWorkArrangement) {

		Optional<WorkArrangement> workArrangement = workArrangementRepository.findById(id);

		if (workArrangement.isEmpty()) {
			return workArrangement;
		}

		WorkArrangement existingWorkArrangement = workArrangement.get();

		existingWorkArrangement.setArrangement(newWorkArrangement.getArrangement());

		return Optional.of(workArrangementRepository.save(existingWorkArrangement));
	}
	

}
