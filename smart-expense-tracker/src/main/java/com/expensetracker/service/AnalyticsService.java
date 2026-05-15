package com.expensetracker.service;

import com.expensetracker.dto.AnalyticsDTO;
import com.expensetracker.dto.DashboardDTO;
import com.expensetracker.model.Transaction;
import com.expensetracker.model.User;
import com.expensetracker.repository.TransactionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.time.YearMonth;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class AnalyticsService {
    
    @Autowired
    private TransactionRepository transactionRepository;
    
    @Autowired
    private UserService userService;
    
    @Autowired
    private TransactionService transactionService;
    
    public DashboardDTO getDashboard(Long userId) {
        User user = userService.getUserById(userId);
        
        Double totalIncome = transactionService.getTotalIncome(userId);
        Double totalExpense = transactionService.getTotalExpense(userId);
        Double balance = totalIncome - totalExpense;
        Double budgetRemaining = user.getBudget() - totalExpense;
        Double budgetPercentage = (totalExpense / user.getBudget()) * 100;
        Integer transactionCount = transactionRepository.findByUser(user).size();
        
        return DashboardDTO.builder()
                .totalIncome(totalIncome)
                .totalExpense(totalExpense)
                .balance(balance)
                .budgetRemaining(budgetRemaining)
                .budgetPercentage(budgetPercentage)
                .transactionCount(transactionCount)
                .build();
    }
    
    public List<AnalyticsDTO> getCategoryAnalytics(Long userId, String type) {
        User user = userService.getUserById(userId);
        List<Transaction> transactions = transactionRepository.findByUserAndType(user, type);
        
        Map<String, Double> categoryTotals = new HashMap<>();
        Map<String, Long> categoryCounts = new HashMap<>();
        
        for (Transaction t : transactions) {
            categoryTotals.put(t.getCategory(), 
                categoryTotals.getOrDefault(t.getCategory(), 0.0) + t.getAmount());
            categoryCounts.put(t.getCategory(), 
                categoryCounts.getOrDefault(t.getCategory(), 0L) + 1);
        }
        
        return categoryTotals.entrySet().stream()
                .map(entry -> new AnalyticsDTO(
                    entry.getKey(),
                    entry.getValue(),
                    categoryCounts.get(entry.getKey()),
                    type
                ))
                .sorted(Comparator.comparingDouble(AnalyticsDTO::getTotalAmount).reversed())
                .collect(Collectors.toList());
    }
    
    public List<AnalyticsDTO> getMonthlyCategoryAnalytics(Long userId, String type, int year, int month) {
        User user = userService.getUserById(userId);
        YearMonth yearMonth = YearMonth.of(year, month);
        LocalDateTime startDate = yearMonth.atDay(1).atStartOfDay();
        LocalDateTime endDate = yearMonth.atEndOfMonth().atTime(23, 59, 59);
        
        List<Transaction> transactions = transactionRepository
                .findByUserTypeAndDateRange(user, type, startDate, endDate);
        
        Map<String, Double> categoryTotals = new HashMap<>();
        Map<String, Long> categoryCounts = new HashMap<>();
        
        for (Transaction t : transactions) {
            categoryTotals.put(t.getCategory(), 
                categoryTotals.getOrDefault(t.getCategory(), 0.0) + t.getAmount());
            categoryCounts.put(t.getCategory(), 
                categoryCounts.getOrDefault(t.getCategory(), 0L) + 1);
        }
        
        return categoryTotals.entrySet().stream()
                .map(entry -> new AnalyticsDTO(
                    entry.getKey(),
                    entry.getValue(),
                    categoryCounts.get(entry.getKey()),
                    type
                ))
                .sorted(Comparator.comparingDouble(AnalyticsDTO::getTotalAmount).reversed())
                .collect(Collectors.toList());
    }
    
    public Map<Integer, Double> getMonthlyTrend(Long userId, String type, int year) {
        User user = userService.getUserById(userId);
        Map<Integer, Double> monthlyTrend = new LinkedHashMap<>();
        
        for (int month = 1; month <= 12; month++) {
            YearMonth yearMonth = YearMonth.of(year, month);
            LocalDateTime startDate = yearMonth.atDay(1).atStartOfDay();
            LocalDateTime endDate = yearMonth.atEndOfMonth().atTime(23, 59, 59);
            
            Double monthlyAmount = transactionRepository
                    .findByUserTypeAndDateRange(user, type, startDate, endDate).stream()
                    .mapToDouble(Transaction::getAmount)
                    .sum();
            
            monthlyTrend.put(month, monthlyAmount);
        }
        
        return monthlyTrend;
    }
}
