package com.internportal.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "donations")
public class Donation {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "intern_id", nullable = false)
    private Intern intern;
    
    @Column(nullable = false)
    private Double amount;
    
    @Column(name = "donor_name")
    private String donorName;
    
    @Column(name = "donor_email")
    private String donorEmail;
    
    @Column(name = "donation_date")
    private LocalDateTime donationDate;
    
    @Enumerated(EnumType.STRING)
    private DonationStatus status;
    
    public enum DonationStatus {
        PENDING, COMPLETED, FAILED, REFUNDED
    }

    // Constructors
    public Donation() {}
    
    public Donation(Intern intern, Double amount, String donorName, String donorEmail) {
        this.intern = intern;
        this.amount = amount;
        this.donorName = donorName;
        this.donorEmail = donorEmail;
        this.donationDate = LocalDateTime.now();
        this.status = DonationStatus.PENDING;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public Intern getIntern() { return intern; }
    public void setIntern(Intern intern) { this.intern = intern; }
    
    public Double getAmount() { return amount; }
    public void setAmount(Double amount) { this.amount = amount; }
    
    public String getDonorName() { return donorName; }
    public void setDonorName(String donorName) { this.donorName = donorName; }
    
    public String getDonorEmail() { return donorEmail; }
    public void setDonorEmail(String donorEmail) { this.donorEmail = donorEmail; }
    
    public LocalDateTime getDonationDate() { return donationDate; }
    public void setDonationDate(LocalDateTime donationDate) { this.donationDate = donationDate; }
    
    public DonationStatus getStatus() { return status; }
    public void setStatus(DonationStatus status) { this.status = status; }

    @PrePersist
    protected void onCreate() {
        if (donationDate == null) {
            donationDate = LocalDateTime.now();
        }
    }
}