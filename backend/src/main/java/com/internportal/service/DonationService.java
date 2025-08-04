

package com.internportal.service;

import com.internportal.entity.Donation;
import com.internportal.entity.Intern;
import com.internportal.exception.InternNotFoundException;
import com.internportal.repository.DonationRepository;
import com.internportal.repository.InternRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@Transactional
public class DonationService {

    @Autowired
    private DonationRepository donationRepository;

    @Autowired
    private InternRepository internRepository;

    @Autowired
    private InternService internService;

    @Autowired
    private RewardService rewardService;

    public Donation createDonation(Long internId, Double amount, String donorName, String donorEmail) {
        Intern intern = internRepository.findById(internId)
                .orElseThrow(() -> new InternNotFoundException("Intern not found with id: " + internId));

        Donation donation = new Donation(intern, amount, donorName, donorEmail);
        donation = donationRepository.save(donation);

        intern.setDonationsRaised(intern.getDonationsRaised() + amount);
        internRepository.save(intern);

        internService.updateRankings();
        rewardService.checkAndUnlockRewards(internId);

        return donation;
    }

    public Donation processDonation(Long donationId, Donation.DonationStatus status) {
        Donation donation = donationRepository.findById(donationId)
                .orElseThrow(() -> new RuntimeException("Donation not found with id: " + donationId));

        donation.setStatus(status);
        return donationRepository.save(donation);
    }

    @Transactional(readOnly = true)
    public List<Donation> getDonationsByIntern(Long internId) {
        Intern intern = internRepository.findById(internId)
                .orElseThrow(() -> new InternNotFoundException("Intern not found with id: " + internId));
        return donationRepository.findByInternOrderByDonationDateDesc(intern);
    }

    @Transactional(readOnly = true)
    public Double getTotalDonationsByIntern(Long internId) {
        Intern intern = internRepository.findById(internId)
                .orElseThrow(() -> new InternNotFoundException("Intern not found with id: " + internId));
        Double total = donationRepository.getTotalDonationsByIntern(intern);
        return total != null ? total : 0.0;
    }

    @Transactional(readOnly = true)
    public List<Donation> getDonationsByDateRange(Long internId, LocalDateTime startDate, LocalDateTime endDate) {
        Intern intern = internRepository.findById(internId)
                .orElseThrow(() -> new InternNotFoundException("Intern not found with id: " + internId));
        return donationRepository.findDonationsByInternAndDateRange(intern, startDate, endDate);
    }
}
