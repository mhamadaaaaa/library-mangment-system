/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.library.catalog_book_service.dto;

/**
 *
 * @author WAFAco
 */

public class BookDTO {

    private Long id; // يمكن تركه للعرض فقط
    private String name;
    private String author;
    private Long deptId;

    // Constructor
    public BookDTO() {}

    public BookDTO(Long id, String name, String author, Long deptId) {
        this.id = id;
        this.name = name;
        this.author = author;
        this.deptId = deptId;
        
    }

    // getters & setters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public Long getDeptId() {
        return deptId;
    }

    public void setDeptId(Long deptId) {
        this.deptId = deptId;
    }

   

}

