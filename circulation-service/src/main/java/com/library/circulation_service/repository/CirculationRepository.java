/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.library.circulation_service.repository;

import com.library.circulation_service.entity.Circulation;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 *
 * @author WAFAco
 */
public interface CirculationRepository extends JpaRepository<Circulation, Long> {
    
}
