package com.github.kiefferjo73.jobtracker.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.github.kiefferjo73.jobtracker.entity.JobApplicationNotes;

public interface JobApplicationNotesRepository extends JpaRepository<JobApplicationNotes, Integer> {
	
	

}
