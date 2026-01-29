package com.library.circulation_service.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class CirculationsDashboardController {

    @GetMapping("/circulations-dashboard")
    public String showDashboard() {
        return "forward:/circulations.html";
    }
}