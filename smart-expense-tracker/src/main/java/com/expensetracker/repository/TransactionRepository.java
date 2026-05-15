package com.expensetracker.repository;

import com.expensetracker.model.Transaction;
import com.expensetracker.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface TransactionRepository extends JpaRepository<Transaction, Long> {
    List<Transaction> findByUser(User user);
    
    List<Transaction> findByUserAndType(User user, String type);
    
    List<Transaction> findByUserAndCategory(User user, String category);
    
    List<Transaction> findByUserAndTypeAndTransactionDateBetween(
        User user, 
        String type, 
        LocalDateTime startDate, 
        LocalDateTime endDate
    );
    
    @Query("SELECT t FROM Transaction t WHERE t.user = :user AND t.type = :type " +
           "AND t.transactionDate BETWEEN :startDate AND :endDate")
    List<Transaction> findByUserTypeAndDateRange(
        @Param("user") User user,
        @Param("type") String type,
        @Param("startDate") LocalDateTime startDate,
        @Param("endDate") LocalDateTime endDate
    );
    
    @Query("SELECT t FROM Transaction t WHERE t.user = :user " +
           "AND t.transactionDate BETWEEN :startDate AND :endDate")
    List<Transaction> findByUserAndDateRange(
        @Param("user") User user,
        @Param("startDate") LocalDateTime startDate,
        @Param("endDate") LocalDateTime endDate
    );
    
    @Query("SELECT t FROM Transaction t WHERE t.user = :user " +
           "AND LOWER(t.description) LIKE LOWER(CONCAT('%', :searchTerm, '%')) " +
           "OR LOWER(t.category) LIKE LOWER(CONCAT('%', :searchTerm, '%'))")
    List<Transaction> searchTransactions(
        @Param("user") User user,
        @Param("searchTerm") String searchTerm
    );
}
