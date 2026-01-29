/* 
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/SQLTemplate.sql to edit this template
 */
/**
 * Author:  WAFAco
 * Created: ٢٦‏/٠١‏/٢٠٢٦
 */

-- ---------------------------
-- جدول الأقسام Department
-- ---------------------------
CREATE TABLE IF NOT EXISTS department (id SERIAL PRIMARY KEY,name VARCHAR(255) NOT NULL
);

-- بيانات أولية للأقسام
INSERT INTO department(name) VALUES ('Computer Science');
INSERT INTO department(name) VALUES ('Mathematics');
INSERT INTO department(name) VALUES ('Physics');
