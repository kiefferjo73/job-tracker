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
@Table(name = "job_application_notes")
public class JobApplicationNotes {	

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	
	
	@Column(name = "id", nullable = false)	
	private Integer id;

	@ManyToOne(optional = false)
	@JoinColumn(name = "fk_job_application", nullable = false)
	private JobApplication jobApplication;

	@ManyToOne
	@JoinColumn(name = "fk_application_status_history")
	private ApplicationStatusHistory applicationStatusHistory;
	
	@Column(name = "note_date", nullable = false)	
	private LocalDateTime noteDate;

	@Column(name = "note", nullable = false)	
	private String note;

	public JobApplicationNotes() {
		super();
	}
	
	public JobApplicationNotes(JobApplication jobApplication, ApplicationStatusHistory applicationStatusHistory, LocalDateTime noteDate,
			String note) {
		super();
		this.jobApplication = jobApplication;
		this.applicationStatusHistory = applicationStatusHistory;
		this.noteDate = noteDate;
		this.note = note;
	}

	public JobApplication getJobApplication() {
		return jobApplication;
	}

	public void setJobApplication(JobApplication jobApplication) {
		this.jobApplication = jobApplication;
	}

	public ApplicationStatusHistory getApplicationStatusHistory() {
		return applicationStatusHistory;
	}

	public void setApplicationStatusHistory(ApplicationStatusHistory applicationStatusHistory) {
		this.applicationStatusHistory = applicationStatusHistory;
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
