package org.delcom.app;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.ConfigurableApplicationContext;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.mockStatic;

@SpringBootTest
class ApplicationTests {

    @Test
    @DisplayName("Main method should run SpringApplication")
    void mainMethod_ShouldRunSpringApplication() {
        // Mock SpringApplication.run agar tidak benar-benar mengangkat server saat unit test method main
        try (var mockedSpring = mockStatic(SpringApplication.class)) {
            ConfigurableApplicationContext mockContext = mock(ConfigurableApplicationContext.class);
            
            mockedSpring.when(() -> SpringApplication.run(Application.class, new String[] {}))
                    .thenReturn(mockContext);

            // Jalankan main method
            assertDoesNotThrow(() -> Application.main(new String[] {}));

            // Verifikasi bahwa SpringApplication.run benar-benar dipanggil
            mockedSpring.verify(() -> SpringApplication.run(Application.class, new String[] {}));
        }
    }

    @Test
    @DisplayName("Context Loads without Exception")
    void contextLoads_ShouldNotThrowException() {
        // Test standar Spring Boot untuk memastikan semua Bean berhasil dibuat
    }

    @Test
    @DisplayName("Application class should have @SpringBootApplication annotation")
    void applicationClass_ShouldHaveAnnotation() {
        assertNotNull(Application.class
                .getAnnotation(org.springframework.boot.autoconfigure.SpringBootApplication.class),
                "Class Application harus memiliki anotasi @SpringBootApplication");
    }

    @Test
    @DisplayName("Application class can be instantiated")
    void applicationClass_CanBeInstantiated() {
        assertDoesNotThrow(() -> {
            Application app = new Application();
            assertNotNull(app);
        });
    }
}