package com.github.kiefferjo73.jobtracker.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;


@Entity
@Table(name = "work_arrangement")
public class WorkArrangement {	

	public WorkArrangement(String arrangement) {
		super();
		this.arrangement = arrangement;
	}
	
	public WorkArrangement() {
		super();
	}
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	
	
	@Column(name = "id", nullable = false, unique=true)	
	private Integer id;
	
	@Column(name = "arrangement", nullable = false, unique=true)	
	private String arrangement;

	public String getArrangement() {
		return arrangement;
	}

	public void setArrangement(String arrangement) {
		this.arrangement = arrangement;
	}

	public Integer getId() {
		return id;
	}
}
