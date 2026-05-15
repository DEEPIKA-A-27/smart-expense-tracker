package com.expensetracker.controller;

import com.expensetracker.dto.AnalyticsDTO;
import com.expensetracker.dto.DashboardDTO;
import com.expensetracker.service.AnalyticsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/analytics")
@CrossOrigin(origins = "*")
public class AnalyticsController {
    
    @Autowired
    private AnalyticsService analyticsService;
    
    @GetMapping("/dashboard/{userId}")
    public ResponseEntity<?> getDashboard(@PathVariable Long userId) {
        try {
            DashboardDTO dashboard = analyticsService.getDashboard(userId);
            return ResponseEntity.ok(new ApiResponse("Dashboard data retrieved successfully", dashboard));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(new ApiResponse("Error: " + e.getMessage(), null));
        }
    }
    
    @GetMapping("/category/{userId}/{type}")
    public ResponseEntity<?> getCategoryAnalytics(@PathVariable Long userId, @PathVariable String type) {
        try {
            List<AnalyticsDTO> analytics = analyticsService.getCategoryAnalytics(userId, type);
            return ResponseEntity.ok(new ApiResponse("Category analytics retrieved successfully", analytics));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(new ApiResponse("Error: " + e.getMessage(), null));
        }
    }
    
    @GetMapping("/category-monthly/{userId}/{type}/{year}/{month}")
    public ResponseEntity<?> getMonthlyCategoryAnalytics(@PathVariable Long userId, @PathVariable String type, 
                                                         @PathVariable int year, @PathVariable int month) {
        try {
            List<AnalyticsDTO> analytics = analyticsService.getMonthlyCategoryAnalytics(userId, type, year, month);
            return ResponseEntity.ok(new ApiResponse("Monthly category analytics retrieved successfully", analytics));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(new ApiResponse("Error: " + e.getMessage(), null));
        }
    }
    
    @GetMapping("/trend/{userId}/{type}/{year}")
    public ResponseEntity<?> getMonthlyTrend(@PathVariable Long userId, @PathVariable String type, @PathVariable int year) {
        try {
            Map<Integer, Double> trend = analyticsService.getMonthlyTrend(userId, type, year);
            return ResponseEntity.ok(new ApiResponse("Monthly trend retrieved successfully", trend));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(new ApiResponse("Error: " + e.getMessage(), null));
        }
    }
    
    public static class ApiResponse {
        public String message;
        public Object data;
        
        public ApiResponse(String message, Object data) {
            this.message = message;
            this.data = data;
        }
        
        public String getMessage() {
            return message;
        }
        
        public Object getData() {
            return data;
        }
    }
}
