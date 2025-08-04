package com.internportal.dto;

public class DashboardStatsDTO {
    private Double totalDonations;
    private Integer totalReferrals;
    private Integer currentRank;
    private Double weeklyGrowth;
    private Integer rewardsEarned;

    // Constructors
    public DashboardStatsDTO() {}
    
    public DashboardStatsDTO(Double totalDonations, Integer totalReferrals, 
                           Integer currentRank, Double weeklyGrowth, Integer rewardsEarned) {
        this.totalDonations = totalDonations;
        this.totalReferrals = totalReferrals;
        this.currentRank = currentRank;
        this.weeklyGrowth = weeklyGrowth;
        this.rewardsEarned = rewardsEarned;
    }

    // Getters and Setters
    public Double getTotalDonations() { return totalDonations; }
    public void setTotalDonations(Double totalDonations) { this.totalDonations = totalDonations; }
    
    public Integer getTotalReferrals() { return totalReferrals; }
    public void setTotalReferrals(Integer totalReferrals) { this.totalReferrals = totalReferrals; }
    
    public Integer getCurrentRank() { return currentRank; }
    public void setCurrentRank(Integer currentRank) { this.currentRank = currentRank; }
    
    public Double getWeeklyGrowth() { return weeklyGrowth; }
    public void setWeeklyGrowth(Double weeklyGrowth) { this.weeklyGrowth = weeklyGrowth; }
    
    public Integer getRewardsEarned() { return rewardsEarned; }
    public void setRewardsEarned(Integer rewardsEarned) { this.rewardsEarned = rewardsEarned; }
}