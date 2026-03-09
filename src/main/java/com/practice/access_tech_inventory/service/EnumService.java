package com.practice.access_tech_inventory.service;

import com.practice.access_tech_inventory.enums.RestockPriority;
import com.practice.access_tech_inventory.enums.StockState;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

@Service
public class EnumService {

    public List<Map<String, String>> getAllStockStates(){
        return Arrays.asList(StockState.values()).stream()
                .map(s -> Map.of("value", s.name(), "label", s.getDisplayName()))
                .toList();
    }

    public List<Map<String, String>> getAllRestockPriorities(){
        return Arrays.stream(RestockPriority.values())
                .map(rp -> Map.of("value", rp.name(), "label", rp.getDisplayName(), "level", String.valueOf(rp.getLevel())))
                .toList();
    }

}