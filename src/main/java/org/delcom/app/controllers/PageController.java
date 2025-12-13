package org.delcom.app.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PageController {

    // 1. Halaman REGISTER (Ini yang kurang sebelumnya)
    @GetMapping("/register")
    public String registerPage() {
        // Mengarahkan ke file: src/main/resources/templates/auth/register.html
        return "auth/register"; 
    }

    // 2. Halaman LOGIN
    @GetMapping("/login")
    public String loginPage() {
        // Mengarahkan ke file: src/main/resources/templates/auth/login.html
        return "auth/login"; 
    }

    // 3. Halaman DASHBOARD (Admin)
    @GetMapping("/dashboard")
    public String dashboardPage() {
        // Mengarahkan ke file: src/main/resources/templates/admin/dashboard.html
        return "admin/dashboard"; 
    }

    // 4. Halaman UTAMA (Mahasiswa/Public)
    @GetMapping("/")
    public String homePage() {
        // Mengarahkan ke file: src/main/resources/templates/pages/home.html
        // (Atau "public/index" tergantung nama file yang Anda simpan sebelumnya)
        return "pages/home"; 
    }
}