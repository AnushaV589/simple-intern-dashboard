package com.internportal.repository;

import com.internportal.entity.Donation;
import com.internportal.entity.Intern;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface DonationRepository extends JpaRepository<Donation, Long> {
    
    List<Donation> findByInternOrderByDonationDateDesc(Intern intern);
    
    @Query("SELECT SUM(d.amount) FROM Donation d WHERE d.intern = :intern AND d.status = 'COMPLETED'")
    Double getTotalDonationsByIntern(@Param("intern") Intern intern);
    
    @Query("SELECT d FROM Donation d WHERE d.intern = :intern AND d.donationDate BETWEEN :startDate AND :endDate")
    List<Donation> findDonationsByInternAndDateRange(@Param("intern") Intern intern, 
                                                     @Param("startDate") LocalDateTime startDate, 
                                                     @Param("endDate") LocalDateTime endDate);
    
    @Query("SELECT COUNT(d) FROM Donation d WHERE d.intern = :intern AND d.status = 'COMPLETED'")
    Long getCompletedDonationCountByIntern(@Param("intern") Intern intern);
    
    @Query("SELECT d FROM Donation d WHERE d.status = :status ORDER BY d.donationDate DESC")
    List<Donation> findByStatus(@Param("status") Donation.DonationStatus status);
    
    @Query("SELECT SUM(d.amount) FROM Donation d WHERE d.donationDate BETWEEN :startDate AND :endDate AND d.status = 'COMPLETED'")
    Double getTotalDonationsInDateRange(@Param("startDate") LocalDateTime startDate, 
                                       @Param("endDate") LocalDateTime endDate);
}