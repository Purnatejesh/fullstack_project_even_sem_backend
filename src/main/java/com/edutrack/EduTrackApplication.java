package com.edutrack;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class EduTrackApplication {

    public static void main(String[] args) {
        SpringApplication.run(EduTrackApplication.class, args);
        System.out.println("========================================");
        System.out.println("  EduTrack Pro Backend Started!");
        System.out.println("  Running on: http://localhost:8080");
        System.out.println("========================================");
    }
}
