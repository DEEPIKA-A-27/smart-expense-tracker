package com.expensetracker.controller;

import com.expensetracker.dto.TransactionDTO;
import com.expensetracker.service.TransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/transactions")
@CrossOrigin(origins = "*")
public class TransactionController {
    
    @Autowired
    private TransactionService transactionService;
    
    @PostMapping("/add/{userId}")
    public ResponseEntity<?> addTransaction(@PathVariable Long userId, @RequestBody TransactionDTO transactionDTO) {
        try {
            var transaction = transactionService.addTransaction(userId, transactionDTO);
            return ResponseEntity.ok(new ApiResponse("Transaction added successfully", transaction));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(new ApiResponse("Error adding transaction: " + e.getMessage(), null));
        }
    }
    
    @GetMapping("/all/{userId}")
    public ResponseEntity<?> getAllTransactions(@PathVariable Long userId) {
        try {
            List<TransactionDTO> transactions = transactionService.getAllTransactions(userId);
            return ResponseEntity.ok(new ApiResponse("Transactions retrieved successfully", transactions));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(new ApiResponse("Error retrieving transactions: " + e.getMessage(), null));
        }
    }
    
    @GetMapping("/type/{userId}/{type}")
    public ResponseEntity<?> getTransactionsByType(@PathVariable Long userId, @PathVariable String type) {
        try {
            List<TransactionDTO> transactions = transactionService.getTransactionsByType(userId, type);
            return ResponseEntity.ok(new ApiResponse("Transactions retrieved successfully", transactions));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(new ApiResponse("Error retrieving transactions: " + e.getMessage(), null));
        }
    }
    
    @GetMapping("/category/{userId}/{category}")
    public ResponseEntity<?> getTransactionsByCategory(@PathVariable Long userId, @PathVariable String category) {
        try {
            List<TransactionDTO> transactions = transactionService.getTransactionsByCategory(userId, category);
            return ResponseEntity.ok(new ApiResponse("Transactions retrieved successfully", transactions));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(new ApiResponse("Error retrieving transactions: " + e.getMessage(), null));
        }
    }
    
    @GetMapping("/monthly/{userId}/{year}/{month}")
    public ResponseEntity<?> getMonthlyTransactions(@PathVariable Long userId, @PathVariable int year, @PathVariable int month) {
        try {
            List<TransactionDTO> transactions = transactionService.getMonthlyTransactions(userId, year, month);
            return ResponseEntity.ok(new ApiResponse("Monthly transactions retrieved successfully", transactions));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(new ApiResponse("Error retrieving transactions: " + e.getMessage(), null));
        }
    }
    
    @GetMapping("/search/{userId}")
    public ResponseEntity<?> searchTransactions(@PathVariable Long userId, @RequestParam String query) {
        try {
            List<TransactionDTO> transactions = transactionService.searchTransactions(userId, query);
            return ResponseEntity.ok(new ApiResponse("Search completed successfully", transactions));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(new ApiResponse("Error searching transactions: " + e.getMessage(), null));
        }
    }
    
    @GetMapping("/income/{userId}")
    public ResponseEntity<?> getTotalIncome(@PathVariable Long userId) {
        try {
            Double totalIncome = transactionService.getTotalIncome(userId);
            return ResponseEntity.ok(new ApiResponse("Total income retrieved", totalIncome));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(new ApiResponse("Error: " + e.getMessage(), null));
        }
    }
    
    @GetMapping("/expense/{userId}")
    public ResponseEntity<?> getTotalExpense(@PathVariable Long userId) {
        try {
            Double totalExpense = transactionService.getTotalExpense(userId);
            return ResponseEntity.ok(new ApiResponse("Total expense retrieved", totalExpense));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(new ApiResponse("Error: " + e.getMessage(), null));
        }
    }
    
    @DeleteMapping("/delete/{transactionId}")
    public ResponseEntity<?> deleteTransaction(@PathVariable Long transactionId) {
        try {
            var transaction = transactionService.deleteTransaction(transactionId);
            return ResponseEntity.ok(new ApiResponse("Transaction deleted successfully", transaction));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(new ApiResponse("Error deleting transaction: " + e.getMessage(), null));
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
