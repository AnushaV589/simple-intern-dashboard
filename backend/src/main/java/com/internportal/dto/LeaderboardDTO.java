package com.internportal.dto;

public class LeaderboardDTO {
    private Long internId;
    private String name;
    private Double donationsRaised;
    private Integer totalReferrals;
    private Integer currentRank;
    private Double weeklyGrowth;

    // Constructors
    public LeaderboardDTO() {}
    
    public LeaderboardDTO(Long internId, String name, Double donationsRaised, 
                         Integer totalReferrals, Integer currentRank, Double weeklyGrowth) {
        this.internId = internId;
        this.name = name;
        this.donationsRaised = donationsRaised;
        this.totalReferrals = totalReferrals;
        this.currentRank = currentRank;
        this.weeklyGrowth = weeklyGrowth;
    }

    // Getters and Setters
    public Long getInternId() { return internId; }
    public void setInternId(Long internId) { this.internId = internId; }
    
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public Double getDonationsRaised() { return donationsRaised; }
    public void setDonationsRaised(Double donationsRaised) { this.donationsRaised = donationsRaised; }
    
    public Integer getTotalReferrals() { return totalReferrals; }
    public void setTotalReferrals(Integer totalReferrals) { this.totalReferrals = totalReferrals; }
    
    public Integer getCurrentRank() { return currentRank; }
    public void setCurrentRank(Integer currentRank) { this.currentRank = currentRank; }
    
    public Double getWeeklyGrowth() { return weeklyGrowth; }
    public void setWeeklyGrowth(Double weeklyGrowth) { this.weeklyGrowth = weeklyGrowth; }
}