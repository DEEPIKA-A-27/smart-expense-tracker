package com.expensetracker.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TransactionDTO {
    private Long id;
    private String type; // INCOME or EXPENSE
    private Double amount;
    private String category;
    private String description;
    private LocalDateTime transactionDate;
}
