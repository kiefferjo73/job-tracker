package com.github.kiefferjo73.jobtracker.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;


@Entity
@Table(name = "application_status")
public class ApplicationStatus {	

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	
	@Column(name = "id", nullable = false, unique=true)	
	private Integer id;
	
	@Column(name = "status", nullable = false, unique=true)	
	private String status;

	public ApplicationStatus(String status) {
		super();
		this.status = status;
	}

	public ApplicationStatus() {
		super();
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public Integer getId() {
		return id;
	}

}
