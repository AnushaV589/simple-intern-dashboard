package com.internportal.dto;

import java.time.LocalDateTime;
import java.util.List;

public class InternDTO {
    private Long id;
    private String name;
    private String email;
    private String referralCode;
    private Double donationsRaised;
    private Integer totalReferrals;
    private Integer currentRank;
    private LocalDateTime createdAt;
    private List<RewardDTO> unlockedRewards;

    // Constructors
    public InternDTO() {}
    
    public InternDTO(Long id, String name, String email, String referralCode, 
                    Double donationsRaised, Integer totalReferrals, Integer currentRank) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.referralCode = referralCode;
        this.donationsRaised = donationsRaised;
        this.totalReferrals = totalReferrals;
        this.currentRank = currentRank;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    
    public String getReferralCode() { return referralCode; }
    public void setReferralCode(String referralCode) { this.referralCode = referralCode; }
    
    public Double getDonationsRaised() { return donationsRaised; }
    public void setDonationsRaised(Double donationsRaised) { this.donationsRaised = donationsRaised; }
    
    public Integer getTotalReferrals() { return totalReferrals; }
    public void setTotalReferrals(Integer totalReferrals) { this.totalReferrals = totalReferrals; }
    
    public Integer getCurrentRank() { return currentRank; }
    public void setCurrentRank(Integer currentRank) { this.currentRank = currentRank; }
    
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    
    public List<RewardDTO> getUnlockedRewards() { return unlockedRewards; }
    public void setUnlockedRewards(List<RewardDTO> unlockedRewards) { this.unlockedRewards = unlockedRewards; }
}