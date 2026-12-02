package com.github.kiefferjo73.jobtracker.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;


@Entity
@Table(name = "application_status_history")
public class ApplicationStatusHistory {	

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	
	
	@Column(name = "id", nullable = false)	
	private Integer id;

	@Column(name = "fk_job_application", nullable = false)	
	private Integer fkJobApplication;
	
	@Column(name = "fk_application_status", nullable = false)	
	private Integer fkApplicationStatus;
	
	@Column(name = "status_date", nullable = false)	
	private LocalDateTime statusDate;

	
	public ApplicationStatusHistory(Integer fkJobApplication, Integer fkApplicationStatus, LocalDateTime statusDate) {
		super();
		this.fkJobApplication = fkJobApplication;
		this.fkApplicationStatus = fkApplicationStatus;
		this.statusDate = statusDate;
	}

	
	public Integer getFkJobApplication() {
		return fkJobApplication;
	}


	public void setFkJobApplication(Integer fkJobApplication) {
		this.fkJobApplication = fkJobApplication;
	}


	public Integer getFkApplicationStatus() {
		return fkApplicationStatus;
	}


	public void setFkApplicationStatus(Integer fkApplicationStatus) {
		this.fkApplicationStatus = fkApplicationStatus;
	}


	public LocalDateTime getStatusDate() {
		return statusDate;
	}


	public void setStatusDate(LocalDateTime statusDate) {
		this.statusDate = statusDate;
	}


	public Integer getId() {
		return id;
	}


	public ApplicationStatusHistory() {
		super();
	}
	
}
