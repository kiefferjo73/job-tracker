

create table job_application (
	id integer generated always as identity primary key,
	fk_company integer not null,
	fk_job_position integer not null,
	advertised_min_pay integer,
	advertised_max_pay integer,
	advertised_date timestamp,
	url text,
	description text,
	constraint chk_job_application_pay_range check (advertised_max_pay >= advertised_min_pay)	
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

create table application_status_history(
	id integer generated always as identity primary key,
	fk_job_application integer not null,
	fk_application_status integer not null,
	status_date timestamp not null
);

alter table job_application
add constraint fk_job_application_company
foreign key (fk_company) references company(id);

alter table job_application
add constraint fk_job_application_job_position
foreign key (fk_job_position) references job_position(id);

alter table application_status_history
add constraint fk_application_status_history_job_application
foreign key (fk_job_application) references job_application(id);

alter table application_status_history
add constraint fk_application_status_history_application_status
foreign key (fk_application_status) references application_status(id);
