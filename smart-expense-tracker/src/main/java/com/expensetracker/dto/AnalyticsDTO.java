package com.expensetracker.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AnalyticsDTO {
    private String category;
    private Double totalAmount;
    private Long count;
    private String type; // INCOME or EXPENSE
}
