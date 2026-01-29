package com.library.catalog_book_service.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class BooksDashboardController {

    @GetMapping("/books-dashboard")
    public String showDashboard() {
        // استخدام forward لضمان بقاء الطلب عبر الـ Gateway ومنفذ 8080
        return "forward:/books-dashboard.html";
    }
}