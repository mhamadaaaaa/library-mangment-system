-- ---------------------------
-- جدول Circulation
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