/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.library.circulation_service.dto;

/**
 *
 * @author WAFAco
 */

public class CirculationDTO {

    private Long id;
   private String borrower_name;
    private Long book_id;


    public CirculationDTO() {}

    public CirculationDTO(Long id, String borrower_name, Long book_id) {
        this.id = id;
        this.borrower_name = borrower_name;
        this.book_id = book_id;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getBorrower_name() {
        return borrower_name;
    }

    public void setBorrower_name(String borrower_name) {
        this.borrower_name = borrower_name;
    }

    public Long getBook_id() {
        return book_id;
    }

    public void setBook_id(Long book_id) {
        this.book_id = book_id;
    }
    

    
}

