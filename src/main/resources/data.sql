INSERT INTO courses (id, course_title, course_code, credits, instructor_name) VALUES
    (1, 'Data Structures', 'CSE-101', 4, 'Dr. Arjun Singh'),
    (2, 'Database Management Systems', 'CSE-102', 4, 'Dr. Meera Patel'),
    (3, 'Operating Systems', 'CSE-201', 4, 'Dr. Rohan Verma'),
    (4, 'Computer Networks', 'CSE-202', 3, 'Dr. Neha Kapoor'),
    (5, 'Java Programming', 'CSE-203', 4, 'Dr. Aniket Rao'),
    (6, 'Software Engineering', 'CSE-204', 3, 'Dr. Priya Nair'),
    (7, 'Artificial Intelligence', 'CSE-301', 4, 'Dr. Kunal Joshi'),
    (8, 'Machine Learning Basics', 'CSE-302', 3, 'Dr. Sneha Iyer'),
    (9, 'Cloud Computing', 'CSE-303', 3, 'Dr. Vivek Sharma'),
    (10, 'Statistics for Engineers', 'MAT-210', 3, 'Dr. Nisha Shah');

INSERT INTO students (id, full_name, email, age, department) VALUES
    (1, 'Aman Gupta', 'aman.gupta@example.com', 20, 'Computer Science'),
    (2, 'Riya Sharma', 'riya.sharma@example.com', 21, 'Information Technology'),
    (3, 'Karan Mehta', 'karan.mehta@example.com', 22, 'Computer Science'),
    (4, 'Pooja Kulkarni', 'pooja.kulkarni@example.com', 19, 'Electronics'),
    (5, 'Vikas Yadav', 'vikas.yadav@example.com', 23, 'Mechanical'),
    (6, 'Nikita Roy', 'nikita.roy@example.com', 20, 'Computer Science'),
    (7, 'Sameer Khan', 'sameer.khan@example.com', 21, 'Civil'),
    (8, 'Ishita Das', 'ishita.das@example.com', 22, 'Information Technology'),
    (9, 'Rahul Bhat', 'rahul.bhat@example.com', 20, 'Electrical'),
    (10, 'Sneha Thomas', 'sneha.thomas@example.com', 21, 'Computer Science');

INSERT INTO student_course (student_id, course_id) VALUES
    (1, 1), (1, 2), (1, 5),
    (2, 2), (2, 4), (2, 6),
    (3, 1), (3, 3), (3, 7),
    (4, 4), (4, 5), (4, 10),
    (5, 6), (5, 9),
    (6, 1), (6, 5), (6, 8),
    (7, 4), (7, 9),
    (8, 2), (8, 7), (8, 8),
    (9, 3), (9, 10),
    (10, 5), (10, 6), (10, 7);

ALTER TABLE students ALTER COLUMN id RESTART WITH 11;
ALTER TABLE courses ALTER COLUMN id RESTART WITH 11;
