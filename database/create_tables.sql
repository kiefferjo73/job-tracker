DROP TABLE IF EXISTS job_application_notes;
DROP TABLE IF EXISTS application_status_history;
DROP TABLE IF EXISTS job_application;
DROP TABLE IF EXISTS application_status;
DROP TABLE IF EXISTS job_position;
DROP TABLE IF EXISTS company;
DROP TABLE IF EXISTS job_location;
DROP TABLE IF EXISTS work_arrangement;
DROP TABLE IF EXISTS employment_type;
DROP TABLE IF EXISTS resume;

create table job_application (
    id integer generated always as identity primary key,
    fk_company integer not null,
    fk_job_position integer not null,
	fk_job_location integer not null,
	fk_work_arrangement integer,
	fk_employment_type integer,
	fk_resume integer,
    advertised_min_pay integer,
    advertised_max_pay integer,
    advertised_date timestamp,
    url text,
    description text,
    constraint chk_job_application_pay_range
        check (advertised_max_pay >= advertised_min_pay)
);

create table company (
    id integer generated always as identity primary key,
    name text not null unique,
    address text,
    phone text
);

create table job_position (
    id integer generated always as identity primary key,
    title text not null unique
);

create table application_status (
    id integer generated always as identity primary key,
    status text not null unique
);

create table application_status_history (
    id integer generated always as identity primary key,
    fk_job_application integer not null,
    fk_application_status integer not null,
    status_date timestamp not null,
	constraint uq_application_status_history_application
    unique (id, fk_job_application)
);

create table job_application_notes (
    id integer generated always as identity primary key,
    fk_job_application integer not null,
    fk_application_status_history integer,
    note_date timestamp not null,
    note text not null
);

create table job_location (
	id integer generated always as identity primary key,
	city text,
	state text,
	country text
);

create table work_arrangement (
	id integer generated always as identity primary key,
	arrangement text not null unique
);

create table employment_type (
	id integer generated always as identity primary key,
	type text not null unique
);

create table resume  (
	id integer generated always as identity primary key,
	name text not null,
	file_name text not null,
	file_content bytea not null,
	created_date timestamp not null
);


alter table job_application
add constraint fk_job_application_company
foreign key (fk_company) references company(id);

alter table job_application
add constraint fk_job_application_job_position
foreign key (fk_job_position) references job_position(id);

alter table job_application
add constraint fk_job_application_job_location
foreign key (fk_job_location) references job_location(id);

alter table job_application
add constraint fk_job_application_work_arrangement
foreign key (fk_work_arrangement) references work_arrangement(id);

alter table job_application
add constraint fk_job_application_employment_type
foreign key (fk_employment_type) 
references employment_type(id);

alter table job_application
add constraint fk_job_application_resume
foreign key (fk_resume) 
references resume(id);

alter table application_status_history
add constraint fk_application_status_history_job_application
foreign key (fk_job_application) 
references job_application(id);

alter table application_status_history
add constraint fk_application_status_history_application_status
foreign key (fk_application_status) 
references application_status(id);

alter table job_application_notes
add constraint fk_job_application_notes_application_status_history
foreign key (fk_application_status_history, fk_job_application)
references application_status_history(id, fk_job_application);

alter table job_application_notes
add constraint fk_job_application_notes_job_application
foreign key (fk_job_application)
references job_application(id);

GRANT SELECT, INSERT, UPDATE, DELETE
ON ALL TABLES IN SCHEMA public TO kiefferjo;

GRANT USAGE, SELECT
ON ALL SEQUENCES IN SCHEMA public TO kiefferjo;