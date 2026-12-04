package com.generated.anvilcoderpetclinicaiup.adapter;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

/**
 * The backend's health endpoint and the pattern of every API controller: the API lives under /api,
 * so it never collides with a route of the Angular application the same jar serves.
 */
@RestController
@RequestMapping("/api")
public class HealthController {

    /**
     * Answers while the context is up; a check that needs more than a running backend gets an
     * endpoint of its own.
     */
    @GetMapping("/health")
    public Map<String, String> health() {
        return Map.of("status", "UP");
    }
}
