BEGIN;

INSERT INTO company (name, address, phone)
VALUES
    ('Acme Software', 'Portland, ME', '207-555-0100'),
    ('Example Technologies', 'Boston, MA', '617-555-0100');

INSERT INTO job_position (title)
VALUES
    ('Java Developer'),
    ('Application Support Engineer');

INSERT INTO application_status (status)
VALUES
    ('Interested'),
    ('Applied'),
    ('Interview Scheduled'),
    ('Interviewed'),
    ('Rejected'),
    ('Offer Received'),
    ('Withdrawn');

INSERT INTO job_location (city, state, country)
VALUES
    ('Portland', 'ME', 'USA'),
    ('Boston', 'MA', 'USA');

INSERT INTO work_arrangement (arrangement)
VALUES
    ('Remote'),
    ('Hybrid'),
    ('On-site');

INSERT INTO employment_type (type)
VALUES
    ('Direct Hire W2'),
    ('Contract W2'),
    ('Contract 1099');

INSERT INTO resume (name, file_name, file_content, created_date)
VALUES
    ('Java Developer Resume', 'java_resume.txt',
     convert_to('Dummy Java resume content', 'UTF8'),
     CURRENT_TIMESTAMP),
    ('Application Support Resume', 'support_resume.txt',
     convert_to('Dummy support resume content', 'UTF8'),
     CURRENT_TIMESTAMP);

INSERT INTO job_application (
    fk_company,
    fk_job_position,
    fk_job_location,
    fk_work_arrangement,
    fk_employment_type,
    fk_resume,
    advertised_min_pay,
    advertised_max_pay,
    advertised_date,
    url,
    description
)
VALUES
    (1, 1, 1, 1, 1, 1, 90000, 120000,
     CURRENT_TIMESTAMP,
     'https://example.com/jobs/1',
     'Java application development'),

    (2, 2, 2, 2, 2, 2, 75000, 100000,
     CURRENT_TIMESTAMP,
     'https://example.com/jobs/2',
     'Enterprise application support'),

    (1, 2, 1, NULL, NULL, NULL, NULL, NULL,
     CURRENT_TIMESTAMP,
     NULL,
     'Application with optional fields omitted');

INSERT INTO application_status_history (
    fk_job_application,
    fk_application_status,
    status_date
)
VALUES
    (1, 1, CURRENT_TIMESTAMP - INTERVAL '5 days'),
    (1, 2, CURRENT_TIMESTAMP - INTERVAL '4 days'),
    (1, 3, CURRENT_TIMESTAMP - INTERVAL '1 day'),
    (2, 1, CURRENT_TIMESTAMP - INTERVAL '3 days'),
    (2, 2, CURRENT_TIMESTAMP - INTERVAL '2 days'),
    (3, 1, CURRENT_TIMESTAMP);

INSERT INTO job_application_notes (
    fk_job_application,
    fk_application_status_history,
    note_date,
    note
)
VALUES
    (1, NULL, CURRENT_TIMESTAMP,
     'General application note'),

    (1, 2, CURRENT_TIMESTAMP,
     'Submitted application online'),

    (1, 3, CURRENT_TIMESTAMP,
     'Recruiter scheduled an interview'),

    (1, 3, CURRENT_TIMESTAMP,
     'Received interview confirmation email'),

    (2, 5, CURRENT_TIMESTAMP,
     'Submitted application with support resume'),

    (3, NULL, CURRENT_TIMESTAMP,
     'Need to research this position');

COMMIT;