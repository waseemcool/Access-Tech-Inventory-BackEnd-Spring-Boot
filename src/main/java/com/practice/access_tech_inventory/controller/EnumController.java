package com.practice.access_tech_inventory.controller;

import com.practice.access_tech_inventory.service.EnumService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/enum")
public class EnumController {

    private final EnumService enumService;

    public EnumController(EnumService enumService) {
        this.enumService = enumService;
    }

    @GetMapping("/stock-states")
    public ResponseEntity<List<Map<String, String>>> getAllStockStates() {
        return ResponseEntity.ok(enumService.getAllStockStates());
    }

    @GetMapping("/restock-priorities")
    public ResponseEntity<List<Map<String, String>>> getAllRestockPriorities() {
        return ResponseEntity.ok(enumService.getAllRestockPriorities());
    }

}


