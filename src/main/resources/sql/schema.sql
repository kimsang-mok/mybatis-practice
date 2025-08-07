CREATE TABLE addresses
(
    address_id SERIAL PRIMARY KEY,
    street     VARCHAR(50) NOT NULL,
    city       VARCHAR(50) NOT NULL,
    state      VARCHAR(50) NOT NULL,
    zip_code   VARCHAR(10) NOT NULL,
    country    VARCHAR(50) NOT NULL
);

CREATE TABLE students
(
    student_id SERIAL PRIMARY KEY,
    name       VARCHAR(50) NOT NULL,
    email      VARCHAR(50) NOT NULL UNIQUE,
    phone      VARCHAR(15) DEFAULT NULL,
    address_id INTEGER,
    CONSTRAINT fk_students_address FOREIGN KEY (address_id) REFERENCES addresses (address_id) ON DELETE CASCADE
);

CREATE TABLE tutors
(
    tutor_id   SERIAL PRIMARY KEY,
    name       VARCHAR(50) NOT NULL,
    email      VARCHAR(50) NOT NULL UNIQUE,
    phone      VARCHAR(15) DEFAULT NULL,
    address_id INTEGER     DEFAULT NULL,
    CONSTRAINT fk_tutors_address FOREIGN KEY (address_id) REFERENCES addresses (address_id)
);

CREATE TABLE courses
(
    course_id   SERIAL PRIMARY KEY,
    name        VARCHAR(100) NOT NULL,
    description VARCHAR(512) DEFAULT NULL,
    start_date  DATE         DEFAULT NULL,
    end_date    DATE         DEFAULT NULL,
    tutor_id    INTEGER      NOT NULL,
    CONSTRAINT fk_courses_tutor FOREIGN KEY (tutor_id) REFERENCES tutors (tutor_id)
);