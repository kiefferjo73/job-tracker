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
@Table(name = "job_application")	
public class JobApplication {


	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)

	@Column(name = "id", nullable = false, unique = true)
	private Integer id;

	@ManyToOne(optional = false)
	@JoinColumn(name = "fk_company", nullable = false)
	private Company company;

	@ManyToOne(optional = false)
	@JoinColumn(name = "fk_job_position", nullable = false)
	private JobPosition jobPosition;

	@ManyToOne(optional = false)
	@JoinColumn(name = "fk_job_location", nullable = false)
	private JobLocation jobLocation;

	@ManyToOne
	@JoinColumn(name = "fk_work_arrangement")
	private WorkArrangement workArrangement;

	@ManyToOne
	@JoinColumn(name = "fk_employment_type")
	private EmploymentType employmentType;

	@ManyToOne
	@JoinColumn(name = "fk_resume")
	private Resume resume;

	@Column(name = "advertised_min_pay")
	private Integer advertisedMinPay;

	@Column(name = "advertised_max_pay")
	private Integer advertisedMaxPay;

	@Column(name = "advertised_date")
	private LocalDateTime advertisedDate;

	@Column(name = "url")
	private String url;

	@Column(name = "description")
	private String description;

	public JobApplication() {
		super();
	}

	public JobApplication(Company company, JobPosition jobPosition, JobLocation jobLocation, WorkArrangement workArrangement,
			EmploymentType employmentType, Resume resume, Integer advertisedMinPay, Integer advertisedMaxPay,
			LocalDateTime advertisedDate, String url, String description) {
		super();
		this.company = company;
		this.jobPosition = jobPosition;
		this.jobLocation = jobLocation;
		this.workArrangement = workArrangement;
		this.employmentType = employmentType;
		this.resume = resume;
		this.advertisedMinPay = advertisedMinPay;
		this.advertisedMaxPay = advertisedMaxPay;
		this.advertisedDate = advertisedDate;
		this.url = url;
		this.description = description;
	}

	public Company getCompany() {
		return company;
	}

	public void setCompany(Company company) {
		this.company = company;
	}

	public JobPosition getJobPosition() {
		return jobPosition;
	}

	public void setJobPosition(JobPosition jobPosition) {
		this.jobPosition = jobPosition;
	}

	public JobLocation getJobLocation() {
		return jobLocation;
	}

	public void setJobLocation(JobLocation jobLocation) {
		this.jobLocation = jobLocation;
	}

	public WorkArrangement getWorkArrangement() {
		return workArrangement;
	}

	public void setWorkArrangement(WorkArrangement workArrangement) {
		this.workArrangement = workArrangement;
	}

	public EmploymentType getEmploymentType() {
		return employmentType;
	}

	public void setEmploymentType(EmploymentType employmentType) {
		this.employmentType = employmentType;
	}

	public Resume getResume() {
		return resume;
	}

	public void setResume(Resume resume) {
		this.resume = resume;
	}

	public Integer getAdvertisedMinPay() {
		return advertisedMinPay;
	}

	public void setAdvertisedMinPay(Integer advertisedMinPay) {
		this.advertisedMinPay = advertisedMinPay;
	}

	public Integer getAdvertisedMaxPay() {
		return advertisedMaxPay;
	}

	public void setAdvertisedMaxPay(Integer advertisedMaxPay) {
		this.advertisedMaxPay = advertisedMaxPay;
	}

	public LocalDateTime getAdvertisedDate() {
		return advertisedDate;
	}

	public void setAdvertisedDate(LocalDateTime advertisedDate) {
		this.advertisedDate = advertisedDate;
	}

	public String getUrl() {
		return url;
	}

	public void setUrl(String url) {
		this.url = url;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public Integer getId() {
		return id;
	}
}