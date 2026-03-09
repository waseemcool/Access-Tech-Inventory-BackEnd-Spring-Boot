package com.practice.access_tech_inventory.controller;

import com.practice.access_tech_inventory.dto.AnalyticsResponseDTO;
import com.practice.access_tech_inventory.service.AnalyticsService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/analytics")
public class AnalyticsController {

    private final AnalyticsService analyticsService;

    public AnalyticsController(AnalyticsService analyticsService) {
        this.analyticsService = analyticsService;
    }

    @GetMapping
    public ResponseEntity<AnalyticsResponseDTO> getAnalytics(){
        return ResponseEntity.ok(analyticsService.getAnalytics());
    }
}