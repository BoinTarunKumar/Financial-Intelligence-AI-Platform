package com.financeai;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

@SpringBootTest
@ActiveProfiles("test")
class FinancialAIApplicationTests {

    @Test
    void contextLoads() {
        // Ensures the Spring Boot application context loads correctly
        // using the test profile.
    }
}