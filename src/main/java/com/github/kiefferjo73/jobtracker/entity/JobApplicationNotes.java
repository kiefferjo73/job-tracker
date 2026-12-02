package com.github.kiefferjo73.jobtracker.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;


@Entity
@Table(name = "job_application_notes")
public class JobApplicationNotes {	

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	
	
	@Column(name = "id", nullable = false)	
	private Integer id;

	@Column(name = "fk_job_application", nullable = false)	
	private Integer fkJobApplication;
	
	@Column(name = "fk_application_status_history")	
	private Integer fkApplicationStatusHistory;
	
	@Column(name = "note_date", nullable = false)	
	private LocalDateTime noteDate;

	@Column(name = "note", nullable = false)	
	private String note;

	public JobApplicationNotes() {
		super();
	}
	
	public JobApplicationNotes(Integer fkJobApplication, Integer fkApplicationStatusHistory, LocalDateTime noteDate,
			String note) {
		super();
		this.fkJobApplication = fkJobApplication;
		this.fkApplicationStatusHistory = fkApplicationStatusHistory;
		this.noteDate = noteDate;
		this.note = note;
	}

	public Integer getFkJobApplication() {
		return fkJobApplication;
	}

	public void setFkJobApplication(Integer fkJobApplication) {
		this.fkJobApplication = fkJobApplication;
	}

	public Integer getFkApplicationStatusHistory() {
		return fkApplicationStatusHistory;
	}

	public void setFkApplicationStatusHistory(Integer fkApplicationStatusHistory) {
		this.fkApplicationStatusHistory = fkApplicationStatusHistory;
	}

	public LocalDateTime getNoteDate() {
		return noteDate;
	}

	public void setNoteDate(LocalDateTime noteDate) {
		this.noteDate = noteDate;
	}

	public String getNote() {
		return note;
	}

	public void setNote(String note) {
		this.note = note;
	}

	public Integer getId() {
		return id;
	}


	
}
