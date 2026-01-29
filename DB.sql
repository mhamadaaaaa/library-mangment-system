CREATE TABLE IF NOT EXISTS department (id SERIAL PRIMARY KEY,name VARCHAR(255) NOT NULL
);

-- بيانات أولية للأقسام
INSERT INTO department(name) VALUES ('Computer Science');
INSERT INTO department(name) VALUES ('Mathematics');
INSERT INTO department(name) VALUES ('Physics');

CREATE TABLE IF NOT EXISTS book (
    id SERIAL PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    author VARCHAR(255) NOT NULL,
    dept_id BIGINT REFERENCES department(id)
);

-- بيانات أولية للكتب
INSERT INTO book(name, author, dept_id) VALUES ('Intro to CS', 'John Doe', 1);
INSERT INTO book(name, author, dept_id) VALUES ('Algebra', 'Jane Smith', 2);
INSERT INTO book(name, author, dept_id) VALUES ('Quantum Mechanics', 'Albert Einstein', 3);


-- ---------------------------
CREATE TABLE IF NOT EXISTS circulation (
    id SERIAL PRIMARY KEY,
    borrower_name VARCHAR(255) NOT NULL,
    book_id BIGINT REFERENCES book(id)
);

-- بيانات أولية للإعارات
INSERT INTO circulation(borrower_name, book_id) VALUES ('Alice', 1);
INSERT INTO circulation(borrower_name, book_id) VALUES ('Bob', 2);
INSERT INTO circulation(borrower_name, book_id) VALUES ('Charlie', 3);
