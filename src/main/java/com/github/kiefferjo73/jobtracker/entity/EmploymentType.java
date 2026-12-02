package com.github.kiefferjo73.jobtracker.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;


@Entity
@Table(name = "employment_type")
public class EmploymentType {	

	public EmploymentType(String type) {
		super();
		this.type = type;
	}
	
	public EmploymentType() {
		super();
	}
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	
	
	@Column(name = "id", nullable = false, unique=true)	
	private Integer id;
	
	@Column(name = "type", nullable = false, unique=true)	
	private String type;

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public Integer getId() {
		return id;
	}
}
