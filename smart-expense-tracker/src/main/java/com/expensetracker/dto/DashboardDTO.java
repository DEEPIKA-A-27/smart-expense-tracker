package com.expensetracker.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DashboardDTO {
    private Double totalIncome;
    private Double totalExpense;
    private Double balance;
    private Double budgetRemaining;
    private Double budgetPercentage;
    private Integer transactionCount;
}
