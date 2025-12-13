package org.delcom.app.configs;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.nio.file.Paths;

@Configuration
public class WebMvcConfig implements WebMvcConfigurer {

    // 1. Konfigurasi agar file di folder "uploads" bisa dibuka di browser
    // Contoh: http://localhost:8080/uploads/poster1.jpg
    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        String uploadPath = Paths.get("uploads").toAbsolutePath().toUri().toString();
        
        registry.addResourceHandler("/uploads/**")
                .addResourceLocations(uploadPath);
    }


    // Tambahkan di dalam class WebMvcConfig.java

    @Autowired
    private org.delcom.app.interceptors.AuthInterceptor authInterceptor;

    @Override
    public void addInterceptors(org.springframework.web.servlet.config.annotation.InterceptorRegistry registry) {
        // Daftarkan interceptor untuk semua URL API
        registry.addInterceptor(authInterceptor)
                .addPathPatterns("/api/**") // Hanya aktif di URL /api/...
                .excludePathPatterns("/api/auth/**"); // Kecuali login/register (opsional)
    }

    // 2. Konfigurasi CORS (Agar Frontend bisa akses API)
    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/**") // Izinkan semua URL
                .allowedOrigins("*") // Izinkan semua origin (ganti jika sudah production)
                .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS")
                .allowedHeaders("*");
    }
}