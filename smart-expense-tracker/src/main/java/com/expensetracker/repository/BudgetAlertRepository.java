package com.expensetracker.repository;

import com.expensetracker.model.BudgetAlert;
import com.expensetracker.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface BudgetAlertRepository extends JpaRepository<BudgetAlert, Long> {
    List<BudgetAlert> findByUser(User user);
    Optional<BudgetAlert> findByUserAndCategory(User user, String category);
}
