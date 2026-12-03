package com.github.kiefferjo73.jobtracker.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;


@Entity
@Table(name = "application_status_history")
public class ApplicationStatusHistory {	

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	
	
	@Column(name = "id", nullable = false)	
	private Integer id;
	
	@ManyToOne(optional = false)
	@JoinColumn(name = "fk_job_application", nullable = false)
	private JobApplication jobApplication;
	
	@ManyToOne(optional = false)
	@JoinColumn(name = "fk_application_Status", nullable = false)
	private ApplicationStatus applicationStatus;
	
	@Column(name = "status_date", nullable = false)	
	private LocalDateTime statusDate;

	
	public ApplicationStatusHistory(JobApplication jobApplication, ApplicationStatus applicationStatus, LocalDateTime statusDate) {
		super();
		this.jobApplication = jobApplication;
		this.applicationStatus = applicationStatus;
		this.statusDate = statusDate;
	}

	

	public JobApplication getJobApplication() {
		return jobApplication;
	}



	public void setJobApplication(JobApplication jobApplication) {
		this.jobApplication = jobApplication;
	}



	public ApplicationStatus getApplicationStatus() {
		return applicationStatus;
	}



	public void setApplicationStatus(ApplicationStatus applicationStatus) {
		this.applicationStatus = applicationStatus;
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
