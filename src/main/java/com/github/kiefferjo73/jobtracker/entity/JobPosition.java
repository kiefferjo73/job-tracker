package com.github.kiefferjo73.jobtracker.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;


@Entity
@Table(name = "job_position")
public class JobPosition {	

	public JobPosition(String title) {
		super();
		this.title = title;
	}
	

	public JobPosition() {
		super();
	}
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	
	
	@Column(name = "id", nullable = false, unique=true)	
	private Integer id;

	@Column(name = "title", nullable = false, unique=true)	
	private String title;

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public Integer getId() {
		return id;
	}

}
