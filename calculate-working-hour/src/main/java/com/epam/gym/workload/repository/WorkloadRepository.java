package com.epam.gym.workload.repository;

import com.epam.gym.workload.entity.Workload;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface WorkloadRepository extends JpaRepository<Workload, Long> {
    @Query("""
                SELECT 
                    w.username,
                    w.firstName,
                    w.lastName,
                    w.isActive,
                    YEAR(w.trainingDate),
                    MONTH(w.trainingDate),
                    SUM(w.trainingDuration)
                FROM Workload w
                WHERE w.username = :username
                GROUP BY 
                    w.username, w.firstName, w.lastName, w.isActive,
                    YEAR(w.trainingDate), MONTH(w.trainingDate)
            """)
    List<Object[]> getMonthlySummary(String username);
}
