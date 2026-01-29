/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.library.catalog_book_service.repository;

import com.library.catalog_book_service.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 *
 * @author WAFAco
 */
public interface BookRepository extends JpaRepository<Book, Long> {
    
}
