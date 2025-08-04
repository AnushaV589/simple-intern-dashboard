package com.internportal.repository;

import com.internportal.entity.Referral;
import com.internportal.entity.Intern;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface ReferralRepository extends JpaRepository<Referral, Long> {
    
    List<Referral> findByReferrerOrderByReferralDateDesc(Intern referrer);
    
    @Query("SELECT COUNT(r) FROM Referral r WHERE r.referrer = :referrer AND r.status = 'CONVERTED'")
    Long getSuccessfulReferralCountByReferrer(@Param("referrer") Intern referrer);
    
    @Query("SELECT r FROM Referral r WHERE r.referrer = :referrer AND r.referralDate BETWEEN :startDate AND :endDate")
    List<Referral> findReferralsByReferrerAndDateRange(@Param("referrer") Intern referrer, 
                                                      @Param("startDate") LocalDateTime startDate, 
                                                      @Param("endDate") LocalDateTime endDate);
    
    @Query("SELECT SUM(r.conversionAmount) FROM Referral r WHERE r.referrer = :referrer AND r.status = 'CONVERTED'")
    Double getTotalConversionAmountByReferrer(@Param("referrer") Intern referrer);
    
    boolean existsByReferredEmail(String referredEmail);
    
    @Query("SELECT r FROM Referral r WHERE r.status = :status ORDER BY r.referralDate DESC")
    List<Referral> findByStatus(@Param("status") Referral.ReferralStatus status);
}