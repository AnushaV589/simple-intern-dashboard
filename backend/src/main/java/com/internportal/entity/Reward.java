package com.internportal.entity;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "rewards")
public class Reward {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false)
    private String title;
    
    @Column(length = 500)
    private String description;
    
    @Column(name = "required_amount")
    private Double requiredAmount;
    
    @Column(name = "required_referrals")
    private Integer requiredReferrals;
    
    @Enumerated(EnumType.STRING)
    private RewardType type;
    
    @Column(name = "icon_url")
    private String iconUrl;
    
    @Column(name = "is_active")
    private Boolean isActive = true;
    
    @OneToMany(mappedBy = "reward", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<InternReward> internRewards;
    
    public enum RewardType {
        BADGE, GIFT_CARD, MERCHANDISE, CASH_BONUS, CERTIFICATE
    }

    // Constructors
    public Reward() {}
    
    public Reward(String title, String description, Double requiredAmount, Integer requiredReferrals, RewardType type) {
        this.title = title;
        this.description = description;
        this.requiredAmount = requiredAmount;
        this.requiredReferrals = requiredReferrals;
        this.type = type;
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
    
    public Boolean getIsActive() { return isActive; }
    public void setIsActive(Boolean isActive) { this.isActive = isActive; }
    
    public List<InternReward> getInternRewards() { return internRewards; }
    public void setInternRewards(List<InternReward> internRewards) { this.internRewards = internRewards; }
}