package com.internportal.repository;

import com.internportal.entity.InternReward;
import com.internportal.entity.Intern;
import com.internportal.entity.Reward;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface InternRewardRepository extends JpaRepository<InternReward, Long> {
    
    List<InternReward> findByInternOrderByUnlockedAtDesc(Intern intern);
    
    Optional<InternReward> findByInternAndReward(Intern intern, Reward reward);
    
    @Query("SELECT ir FROM InternReward ir WHERE ir.intern = :intern AND ir.isClaimed = false")
    List<InternReward> findUnclaimedRewardsByIntern(@Param("intern") Intern intern);
    
    @Query("SELECT COUNT(ir) FROM InternReward ir WHERE ir.intern = :intern")
    Long getTotalRewardsCountByIntern(@Param("intern") Intern intern);
    
    @Query("SELECT COUNT(ir) FROM InternReward ir WHERE ir.intern = :intern AND ir.isClaimed = true")
    Long getClaimedRewardsCountByIntern(@Param("intern") Intern intern);
    
    boolean existsByInternAndReward(Intern intern, Reward reward);
}