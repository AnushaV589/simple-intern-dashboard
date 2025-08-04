package com.internportal.dto;

import com.internportal.entity.Reward.RewardType;
import java.time.LocalDateTime;

public class RewardDTO {
    private Long id;
    private String title;
    private String description;
    private Double requiredAmount;
    private Integer requiredReferrals;
    private RewardType type;
    private String iconUrl;
    private Boolean isUnlocked;
    private LocalDateTime unlockedAt;
    private Boolean isClaimed;

    // Constructors
    public RewardDTO() {}
    
    public RewardDTO(Long id, String title, String description, Double requiredAmount, 
                    Integer requiredReferrals, RewardType type, String iconUrl) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.requiredAmount = requiredAmount;
        this.requiredReferrals = requiredReferrals;
        this.type = type;
        this.iconUrl = iconUrl;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    
    public Double getRequiredAmount() { return requiredAmount; }
    public void setRequiredAmount(Double requiredAmount) { this.requiredAmount = requiredAmount; }
    
    public Integer getRequiredReferrals() { return requiredReferrals; }
    public void setRequiredReferrals(Integer requiredReferrals) { this.requiredReferrals = requiredReferrals; }
    
    public RewardType getType() { return type; }
    public void setType(RewardType type) { this.type = type; }
    
    public String getIconUrl() { return iconUrl; }
    public void setIconUrl(String iconUrl) { this.iconUrl = iconUrl; }
    
    public Boolean getIsUnlocked() { return isUnlocked; }
    public void setIsUnlocked(Boolean isUnlocked) { this.isUnlocked = isUnlocked; }
    
    public LocalDateTime getUnlockedAt() { return unlockedAt; }
    public void setUnlockedAt(LocalDateTime unlockedAt) { this.unlockedAt = unlockedAt; }
    
    public Boolean getIsClaimed() { return isClaimed; }
    public void setIsClaimed(Boolean isClaimed) { this.isClaimed = isClaimed; }
}