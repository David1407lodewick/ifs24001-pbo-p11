package org.delcom.app.configs;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ApiResponseTests {

    @Test
    void testSuccessResponse() {
        // Test respon sukses dengan data
        ApiResponse<String> response = ApiResponse.success("Data Masuk");
        
        assertEquals(200, response.getStatus());
        assertEquals("Success", response.getMessage());
        assertEquals("Data Masuk", response.getData());
    }

    @Test
    void testErrorResponse() {
        // Test respon error
        ApiResponse<Object> response = ApiResponse.error(404, "Data hilang");

        assertEquals(404, response.getStatus());
        assertEquals("Data hilang", response.getMessage());
        assertNull(response.getData());
    }
    
    @Test
    void testCustomMessage() {
        ApiResponse<String> response = ApiResponse.success("Login Berhasil", "Token123");
        
        assertEquals(200, response.getStatus());
        assertEquals("Login Berhasil", response.getMessage());
        assertEquals("Token123", response.getData());
    }
}