package com.expensetracker.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "budget_alerts")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BudgetAlert {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;
    
    @Column(nullable = false)
    private String category;
    
    @Column(nullable = false)
    private Double categoryBudget;
    
    @Column(nullable = false)
    private Double categorySpent;
    
    @Column(nullable = false)
    private Boolean isTriggered;
    
    @Column(nullable = false)
    private Integer alertPercentage; // Alert at 80%, 100% etc.
    
    @Column(name = "alert_date")
    private LocalDateTime alertDate;
    
    @Column(name = "created_at")
    private LocalDateTime createdAt;
    
    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
    }
}
