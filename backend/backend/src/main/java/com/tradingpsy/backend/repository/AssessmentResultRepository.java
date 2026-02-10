package com.tradingpsy.backend.repository;

import com.tradingpsy.backend.entity.AssessmentResult;
import com.tradingpsy.backend.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface AssessmentResultRepository extends JpaRepository<AssessmentResult, Long> {
    List<AssessmentResult> findByUser(User user);

    Optional<AssessmentResult> findTopByUserOrderByTimestampDesc(User user);
}
