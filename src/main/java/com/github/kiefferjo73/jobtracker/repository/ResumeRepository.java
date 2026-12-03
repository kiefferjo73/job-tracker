package com.github.kiefferjo73.jobtracker.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.github.kiefferjo73.jobtracker.entity.Resume;

public interface ResumeRepository extends JpaRepository<Resume, Integer> {
	
	

}
