INSERT INTO book (isbn, title, author, category, total_copies, available_copies, publish_date) VALUES 
('978-0134685991', 'Effective Java', 'Joshua Bloch', 'Programming', 3, 3, '2018-01-06'),
('978-0596009205', 'Head First Java', 'Kathy Sierra', 'Programming', 2, 2, '2005-02-09'),
('978-0132350884', 'Clean Code', 'Robert Martin', 'Software Engineering', 4, 4, '2008-08-01'),
('978-0201633610', 'Design Patterns', 'Gang of Four', 'Software Engineering', 2, 2, '1994-10-31'),
('978-0137081073', 'The Clean Coder', 'Robert Martin', 'Professional Development', 3, 3, '2011-05-23');

INSERT INTO member (member_id, name, email, phone, join_date, borrowed_books_count) VALUES
('M001', 'Alice Johnson', 'alice@email.com', '555-0101', CURRENT_DATE() - 180, 0),
('M002', 'Bob Smith', 'bob@email.com', '555-0102', CURRENT_DATE() - 120, 0),
('M003', 'Charlie Brown', 'charlie@email.com', '555-0103', CURRENT_DATE() - 60, 0);
