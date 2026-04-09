package com.edutrack;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

// Use NONE web environment + H2 in-memory DB for tests — no MySQL needed
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.NONE)
@ActiveProfiles("test")
class EduTrackApplicationTests {

    @Test
    void contextLoads() {
        System.out.println("EduTrack Pro Backend context loaded successfully!");
    }
}
