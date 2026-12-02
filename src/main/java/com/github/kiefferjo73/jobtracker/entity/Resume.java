package com.github.kiefferjo73.jobtracker.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;


@Entity
@Table(name = "resume")
public class Resume {	

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	
	
	@Column(name = "id", nullable = false)	
	private Integer id;

	@Column(name = "name", nullable = false)	
	private String name;
	
	@Column(name = "file_name", nullable = false)	
	private String fileName;
	
	@Column(name = "file_content", nullable = false)	
	private byte[] fileContent;

	@Column(name = "created_date", nullable = false)	
	private LocalDateTime createdDate;

	public Resume() {
		super();
	}
	

	public Resume(String name, String fileName, byte[] fileContent, LocalDateTime createdDate) {
		super();
		this.name = name;
		this.fileName = fileName;
		this.fileContent = fileContent;
		this.createdDate = createdDate;
	}


	public String getName() {
		return name;
	}


	public void setName(String name) {
		this.name = name;
	}


	public String getFileName() {
		return fileName;
	}


	public void setFileName(String fileName) {
		this.fileName = fileName;
	}


	public byte[] getFileContent() {
		return fileContent;
	}


	public void setFileContent(byte[] fileContent) {
		this.fileContent = fileContent;
	}


	public LocalDateTime getCreatedDate() {
		return createdDate;
	}


	public void setCreatedDate(LocalDateTime createdDate) {
		this.createdDate = createdDate;
	}


	public Integer getId() {
		return id;
	}



	
}
