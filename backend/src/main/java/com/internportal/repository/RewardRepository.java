package com.internportal.repository;

import com.internportal.entity.Reward;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RewardRepository extends JpaRepository<Reward, Long> {
    
    List<Reward> findByIsActiveTrueOrderByRequiredAmountAsc();
    
    @Query("SELECT r FROM Reward r WHERE r.requiredAmount <= :amount AND r.isActive = true")
    List<Reward> findEligibleRewardsByAmount(@Param("amount") Double amount);
    
    @Query("SELECT r FROM Reward r WHERE r.requiredReferrals <= :referrals AND r.isActive = true")
    List<Reward> findEligibleRewardsByReferrals(@Param("referrals") Integer referrals);
    
    @Query("SELECT r FROM Reward r WHERE (r.requiredAmount <= :amount OR r.requiredReferrals <= :referrals) AND r.isActive = true")
    List<Reward> findEligibleRewards(@Param("amount") Double amount, @Param("referrals") Integer referrals);
    
    List<Reward> findByTypeAndIsActiveTrue(Reward.RewardType type);
}