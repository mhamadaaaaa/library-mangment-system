package com.library.department_book_service.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller 
public class DepartmentsDashboradController {

    @GetMapping("/departments-dashboard")
    public String showDashboard() {
        // نغير void إلى String ونستخدم forward
        // الـ forward يضمن بقاء الطلب داخل الـ Gateway (منفذ 8080)
        return "forward:/departments-dashboard.html";
    }
}