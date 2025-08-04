package com.internportal.service;

import com.internportal.dto.InternDTO;
import com.internportal.dto.DashboardStatsDTO;
import com.internportal.dto.LeaderboardDTO;
import com.internportal.entity.Intern;
import com.internportal.exception.InternNotFoundException;
import com.internportal.exception.DuplicateEmailException;
import com.internportal.repository.InternRepository;
import com.internportal.repository.DonationRepository;
import com.internportal.repository.ReferralRepository;
import com.internportal.repository.InternRewardRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class InternService {
    
    @Autowired
    private InternRepository internRepository;
    
    @Autowired
    private DonationRepository donationRepository;
    
    @Autowired
    private ReferralRepository referralRepository;
    
    @Autowired
    private InternRewardRepository internRewardRepository;

    public InternDTO createIntern(String name, String email) {
        if (internRepository.existsByEmail(email)) {
            throw new DuplicateEmailException("Email already exists: " + email);
        }
        
        String referralCode = generateReferralCode(name);
        Intern intern = new Intern(name, email, referralCode);
        intern = internRepository.save(intern);
        
        updateRankings();
        
        return convertToDTO(intern);
    }

    @Transactional(readOnly = true)
    public InternDTO getInternById(Long id) {
        Intern intern = internRepository.findById(id)
            .orElseThrow(() -> new InternNotFoundException("Intern not found with id: " + id));
        return convertToDTO(intern);
    }

    @Transactional(readOnly = true)
    public InternDTO getInternByEmail(String email) {
        Intern intern = internRepository.findByEmail(email)
            .orElseThrow(() -> new InternNotFoundException("Intern not found with email: " + email));
        return convertToDTO(intern);
    }

    @Transactional(readOnly = true)
    public DashboardStatsDTO getDashboardStats(Long internId) {
        Intern intern = internRepository.findById(internId)
            .orElseThrow(() -> new InternNotFoundException("Intern not found with id: " + internId));
        
        Double totalDonations = donationRepository.getTotalDonationsByIntern(intern);
        Long totalReferrals = referralRepository.getSuccessfulReferralCountByReferrer(intern);
        Long rewardsEarned = internRewardRepository.getTotalRewardsCountByIntern(intern);
        
        // Calculate weekly growth (mock calculation)
        Double weeklyGrowth = calculateWeeklyGrowth(intern);
        
        return new DashboardStatsDTO(
            totalDonations != null ? totalDonations : 0.0,
            totalReferrals != null ? totalReferrals.intValue() : 0,
            intern.getCurrentRank(),
            weeklyGrowth,
            rewardsEarned != null ? rewardsEarned.intValue() : 0
        );
    }

    @Transactional(readOnly = true)
    public List<LeaderboardDTO> getLeaderboard() {
        List<Intern> interns = internRepository.findAllOrderByDonationsAndReferrals();
        
        return interns.stream()
            .map(intern -> new LeaderboardDTO(
                intern.getId(),
                intern.getName(),
                intern.getDonationsRaised(),
                intern.getTotalReferrals(),
                intern.getCurrentRank(),
                calculateWeeklyGrowth(intern)
            ))
            .collect(Collectors.toList());
    }

    public InternDTO updateInternDonations(Long internId, Double amount) {
        Intern intern = internRepository.findById(internId)
            .orElseThrow(() -> new InternNotFoundException("Intern not found with id: " + internId));
        
        intern.setDonationsRaised(intern.getDonationsRaised() + amount);
        intern = internRepository.save(intern);
        
        updateRankings();
        
        return convertToDTO(intern);
    }

    public void updateRankings() {
        List<Intern> interns = internRepository.findAllOrderByDonationsAndReferrals();
        
        for (int i = 0; i < interns.size(); i++) {
            Intern intern = interns.get(i);
            intern.setCurrentRank(i + 1);
            internRepository.save(intern);
        }
    }

    private String generateReferralCode(String name) {
        String baseCode = name.toLowerCase().replaceAll("\\s+", "") + "2025";
        String referralCode = baseCode;
        int counter = 1;
        
        while (internRepository.existsByReferralCode(referralCode)) {
            referralCode = baseCode + counter;
            counter++;
        }
        
        return referralCode;
    }

    private Double calculateWeeklyGrowth(Intern intern) {
        // Mock calculation - in real app, this would calculate actual weekly growth
        return Math.random() * 30 + 5;
    }

    private InternDTO convertToDTO(Intern intern) {
        return new InternDTO(
            intern.getId(),
            intern.getName(),
            intern.getEmail(),
            intern.getReferralCode(),
            intern.getDonationsRaised(),
            intern.getTotalReferrals(),
            intern.getCurrentRank()
        );
    }
    
    @Transactional(readOnly = true)
    public List<InternDTO> getAllInterns() {
        return internRepository.findAll().stream()
            .map(this::convertToDTO)
            .collect(Collectors.toList());
    }

}