/* 
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/SQLTemplate.sql to edit this template
 */
/**
 * Author:  WAFAco
 * Created: ٢٦‏/٠١‏/٢٠٢٦
 */

-- ---------------------------
-- جدول الكتب Book
-- ---------------------------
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
