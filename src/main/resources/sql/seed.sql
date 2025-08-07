INSERT INTO addresses (address_id, street, city, state, zip_code, country)
VALUES (1, '4891 Pacific Hwy', 'San Diego', 'CA', '92110', 'San Diego'),
       (2, '2400 N Jefferson St', 'Perry', 'FL', '32347', 'Taylor'),
       (3, '710 N Cable Rd', 'Lima', 'OH', '45825', 'Allen'),
       (4, '5108 W Gore Blvd', 'Lawton', 'OK', '32365', 'Comanche');


INSERT INTO tutors (tutor_id, name, email, phone, address_id)
VALUES (1, 'John', 'john@gmail.com', '111-222-3333', 1),
       (2, 'Ken', 'ken@gmail.com', '111-222-3333', 1),
       (3, 'Paul', 'paul@gmail.com', '123-321-4444', 2),
       (4, 'Mike', 'mike@gmail.com', '123-321-4444', 2);


INSERT INTO courses (course_id, name, description, start_date, end_date, tutor_id)
VALUES (1, 'Quickstart Core Java', 'Core Java Programming', '2025-03-01', '2025-04-15', 1),
       (2, 'Quickstart JavaEE6', 'Enterprise App Development using JavaEE6', '2025-04-01', '2025-08-30', 1),
       (3, 'MyBatis3 Premier', 'MyBatis 3 framework', '2025-06-01', '2025-07-15', 2);

SELECT setval('courses_course_id_seq', (SELECT MAX(course_id) FROM courses));
