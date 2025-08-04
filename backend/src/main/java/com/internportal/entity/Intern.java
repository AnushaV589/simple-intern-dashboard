package com.internportal.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "interns")
public class Intern {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false)
    private String name;
    
    @Column(nullable = false, unique = true)
    private String email;
    
    @Column(nullable = false, unique = true, name = "referral_code")
    private String referralCode;
    
    @Column(name = "donations_raised")
    private Double donationsRaised = 0.0;
    
    @Column(name = "total_referrals")
    private Integer totalReferrals = 0;
    
    @Column(name = "current_rank")
    private Integer currentRank;
    
    @Column(name = "created_at")
    private LocalDateTime createdAt;
    
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
    
    @OneToMany(mappedBy = "intern", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Donation> donations;
    
    @OneToMany(mappedBy = "referrer", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Referral> referrals;
    
    @OneToMany(mappedBy = "intern", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<InternReward> rewards;

    // Constructors
    public Intern() {}
    
    public Intern(String name, String email, String referralCode) {
        this.name = name;
        this.email = email;
        this.referralCode = referralCode;
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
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
    
    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
    
    public List<Donation> getDonations() { return donations; }
    public void setDonations(List<Donation> donations) { this.donations = donations; }
    
    public List<Referral> getReferrals() { return referrals; }
    public void setReferrals(List<Referral> referrals) { this.referrals = referrals; }
    
    public List<InternReward> getRewards() { return rewards; }
    public void setRewards(List<InternReward> rewards) { this.rewards = rewards; }

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }
}