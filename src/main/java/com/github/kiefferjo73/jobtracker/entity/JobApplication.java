package com.github.kiefferjo73.jobtracker.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;


@Entity
@Table(name = "job_application")	
public class JobApplication {


	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)

	@Column(name = "id", nullable = false, unique = true)
	private Integer id;

	@Column(name = "fk_company", nullable = false)
	private Integer fkCompany;

	@Column(name = "fk_job_position", nullable = false)
	private Integer fkJobPosition;

	@Column(name = "fk_job_location", nullable = false)
	private Integer fkJobLocation;

	@Column(name = "fk_work_arrangement")
	private Integer fkWorkArrangement;

	@Column(name = "fk_employment_type")
	private Integer fkEmploymentType;

	@Column(name = "fk_resume")
	private Integer fkResume;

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

	public JobApplication(Integer fkCompany, Integer fkJobPosition, Integer fkJobLocation, Integer fkWorkArrangement,
			Integer fkEmploymentType, Integer fkResume, Integer advertisedMinPay, Integer advertisedMaxPay,
			LocalDateTime advertisedDate, String url, String description) {
		super();
		this.fkCompany = fkCompany;
		this.fkJobPosition = fkJobPosition;
		this.fkJobLocation = fkJobLocation;
		this.fkWorkArrangement = fkWorkArrangement;
		this.fkEmploymentType = fkEmploymentType;
		this.fkResume = fkResume;
		this.advertisedMinPay = advertisedMinPay;
		this.advertisedMaxPay = advertisedMaxPay;
		this.advertisedDate = advertisedDate;
		this.url = url;
		this.description = description;
	}

	public Integer getId() {
		return id;
	}
}