package com.internportal.repository;

import com.internportal.entity.Intern;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface InternRepository extends JpaRepository<Intern, Long> {
    
    Optional<Intern> findByEmail(String email);
    
    Optional<Intern> findByReferralCode(String referralCode);
    
    @Query("SELECT i FROM Intern i ORDER BY i.donationsRaised DESC, i.totalReferrals DESC")
    List<Intern> findAllOrderByDonationsAndReferrals();
    
    @Query("SELECT i FROM Intern i WHERE i.donationsRaised >= :minAmount ORDER BY i.donationsRaised DESC")
    List<Intern> findTopPerformers(@Param("minAmount") Double minAmount);
    
    @Query("SELECT COUNT(i) FROM Intern i WHERE i.donationsRaised > :amount")
    Long countInternsWithMoreDonations(@Param("amount") Double amount);
    
    @Query("SELECT i FROM Intern i WHERE i.currentRank <= :topN ORDER BY i.currentRank ASC")
    List<Intern> findTopNInterns(@Param("topN") Integer topN);
    
    @Query("SELECT SUM(i.donationsRaised) FROM Intern i")
    Double getTotalDonationsAcrossAllInterns();
    
    @Query("SELECT AVG(i.donationsRaised) FROM Intern i")
    Double getAverageDonationAmount();
    
    boolean existsByEmail(String email);
    
    boolean existsByReferralCode(String referralCode);
}