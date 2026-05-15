package com.expensetracker.service;

import com.expensetracker.dto.TransactionDTO;
import com.expensetracker.model.Transaction;
import com.expensetracker.model.User;
import com.expensetracker.repository.TransactionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.time.YearMonth;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class TransactionService {
    
    @Autowired
    private TransactionRepository transactionRepository;
    
    @Autowired
    private UserService userService;
    
    public Transaction addTransaction(Long userId, TransactionDTO transactionDTO) {
        User user = userService.getUserById(userId);
        
        Transaction transaction = Transaction.builder()
                .user(user)
                .type(transactionDTO.getType())
                .amount(transactionDTO.getAmount())
                .category(transactionDTO.getCategory())
                .description(transactionDTO.getDescription())
                .transactionDate(transactionDTO.getTransactionDate() != null ? 
                    transactionDTO.getTransactionDate() : LocalDateTime.now())
                .build();
        
        return transactionRepository.save(transaction);
    }
    
    public List<TransactionDTO> getAllTransactions(Long userId) {
        User user = userService.getUserById(userId);
        return transactionRepository.findByUser(user).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    public List<TransactionDTO> getTransactionsByType(Long userId, String type) {
        User user = userService.getUserById(userId);
        return transactionRepository.findByUserAndType(user, type).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    public List<TransactionDTO> getTransactionsByCategory(Long userId, String category) {
        User user = userService.getUserById(userId);
        return transactionRepository.findByUserAndCategory(user, category).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    public List<TransactionDTO> getMonthlyTransactions(Long userId, int year, int month) {
        User user = userService.getUserById(userId);
        YearMonth yearMonth = YearMonth.of(year, month);
        LocalDateTime startDate = yearMonth.atDay(1).atStartOfDay();
        LocalDateTime endDate = yearMonth.atEndOfMonth().atTime(23, 59, 59);
        
        return transactionRepository.findByUserAndDateRange(user, startDate, endDate).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    public List<TransactionDTO> searchTransactions(Long userId, String searchTerm) {
        User user = userService.getUserById(userId);
        return transactionRepository.searchTransactions(user, searchTerm).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    public Double getTotalIncome(Long userId) {
        User user = userService.getUserById(userId);
        return transactionRepository.findByUserAndType(user, "INCOME").stream()
                .mapToDouble(Transaction::getAmount)
                .sum();
    }
    
    public Double getTotalExpense(Long userId) {
        User user = userService.getUserById(userId);
        return transactionRepository.findByUserAndType(user, "EXPENSE").stream()
                .mapToDouble(Transaction::getAmount)
                .sum();
    }
    
    public Double getMonthlyIncome(Long userId, int year, int month) {
        User user = userService.getUserById(userId);
        YearMonth yearMonth = YearMonth.of(year, month);
        LocalDateTime startDate = yearMonth.atDay(1).atStartOfDay();
        LocalDateTime endDate = yearMonth.atEndOfMonth().atTime(23, 59, 59);
        
        return transactionRepository.findByUserTypeAndDateRange(user, "INCOME", startDate, endDate).stream()
                .mapToDouble(Transaction::getAmount)
                .sum();
    }
    
    public Double getMonthlyExpense(Long userId, int year, int month) {
        User user = userService.getUserById(userId);
        YearMonth yearMonth = YearMonth.of(year, month);
        LocalDateTime startDate = yearMonth.atDay(1).atStartOfDay();
        LocalDateTime endDate = yearMonth.atEndOfMonth().atTime(23, 59, 59);
        
        return transactionRepository.findByUserTypeAndDateRange(user, "EXPENSE", startDate, endDate).stream()
                .mapToDouble(Transaction::getAmount)
                .sum();
    }
    
    public Transaction deleteTransaction(Long transactionId) {
        Transaction transaction = transactionRepository.findById(transactionId)
                .orElseThrow(() -> new RuntimeException("Transaction not found"));
        transactionRepository.delete(transaction);
        return transaction;
    }
    
    private TransactionDTO convertToDTO(Transaction transaction) {
        return new TransactionDTO(
                transaction.getId(),
                transaction.getType(),
                transaction.getAmount(),
                transaction.getCategory(),
                transaction.getDescription(),
                transaction.getTransactionDate()
        );
    }
}
