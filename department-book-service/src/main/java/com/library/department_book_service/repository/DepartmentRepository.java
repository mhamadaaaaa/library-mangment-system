/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.library.department_book_service.repository;

import com.library.department_book_service.entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 *
 * @author WAFAco
 */
public interface DepartmentRepository extends JpaRepository<Department, Long> {
    
}
