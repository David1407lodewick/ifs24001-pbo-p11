package org.delcom.app.configs;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.resource.NoResourceFoundException;

@RestControllerAdvice
public class GlobalExceptionHandler {

    // 1. Menangani Error Logika Bisnis (Password salah, Email double, Kuota penuh)
    // Ini menangkap 'throw new RuntimeException(...)' dari Service
    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<ApiResponse<Object>> handleRuntimeException(RuntimeException e) {
        // Mengembalikan JSON dengan pesan error asli dari Service
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(ApiResponse.error(400, e.getMessage()));
    }

    // 2. Menangani Error 404 (URL tidak ditemukan) - Khusus Spring Boot 3
    @ExceptionHandler(NoResourceFoundException.class)
    public ResponseEntity<ApiResponse<Object>> handleNotFound(NoResourceFoundException e) {
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(ApiResponse.error(404, "URL atau Resource tidak ditemukan: " + e.getResourcePath()));
    }

    // 3. Menangani Error Umum lainnya (Server Error)
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse<Object>> handleGeneralException(Exception e) {
        e.printStackTrace(); // Print error di console server agar bisa dicek programmer
        return ResponseEntity
                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(ApiResponse.error(500, "Terjadi kesalahan internal server: " + e.getMessage()));
    }
}