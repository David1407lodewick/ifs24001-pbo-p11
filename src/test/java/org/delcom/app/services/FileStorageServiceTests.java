package org.delcom.app.services;

import org.junit.jupiter.api.Test;
import org.springframework.mock.web.MockMultipartFile;

import static org.junit.jupiter.api.Assertions.*;

class FileStorageServiceTests {

    @Test
    void testStoreFile() {
        FileStorageService service = new FileStorageService();
        MockMultipartFile file = new MockMultipartFile("file", "hello.txt", "text/plain", "Hello".getBytes());

        String fileName = service.storeFile(file);
        
        assertNotNull(fileName);
        assertTrue(fileName.contains("hello.txt"));
        assertTrue(fileName.length() > "hello.txt".length()); // Karena ada UUID di depan
    }
}