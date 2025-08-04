package com.internportal.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "referrals")
public class Referral {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "referrer_id", nullable = false)
    private Intern referrer;
    
    @Column(name = "referred_email", nullable = false)
    private String referredEmail;
    
    @Column(name = "referred_name")
    private String referredName;
    
    @Column(name = "referral_date")
    private LocalDateTime referralDate;
    
    @Enumerated(EnumType.STRING)
    private ReferralStatus status;
    
    @Column(name = "conversion_amount")
    private Double conversionAmount;
    
    public enum ReferralStatus {
        PENDING, ACTIVE, CONVERTED, INACTIVE
    }

    // Constructors
    public Referral() {}
    
    public Referral(Intern referrer, String referredEmail, String referredName) {
        this.referrer = referrer;
        this.referredEmail = referredEmail;
        this.referredName = referredName;
        this.referralDate = LocalDateTime.now();
        this.status = ReferralStatus.PENDING;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public Intern getReferrer() { return referrer; }
    public void setReferrer(Intern referrer) { this.referrer = referrer; }
    
    public String getReferredEmail() { return referredEmail; }
    public void setReferredEmail(String referredEmail) { this.referredEmail = referredEmail; }
    
    public String getReferredName() { return referredName; }
    public void setReferredName(String referredName) { this.referredName = referredName; }
    
    public LocalDateTime getReferralDate() { return referralDate; }
    public void setReferralDate(LocalDateTime referralDate) { this.referralDate = referralDate; }
    
    public ReferralStatus getStatus() { return status; }
    public void setStatus(ReferralStatus status) { this.status = status; }
    
    public Double getConversionAmount() { return conversionAmount; }
    public void setConversionAmount(Double conversionAmount) { this.conversionAmount = conversionAmount; }

    @PrePersist
    protected void onCreate() {
        if (referralDate == null) {
            referralDate = LocalDateTime.now();
        }
    }
}