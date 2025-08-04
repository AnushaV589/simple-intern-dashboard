package com.internportal.service;

import com.internportal.dto.RewardDTO;
import com.internportal.entity.Intern;
import com.internportal.entity.Reward;
import com.internportal.entity.InternReward;
import com.internportal.exception.InternNotFoundException;
import com.internportal.repository.InternRepository;
import com.internportal.repository.RewardRepository;
import com.internportal.repository.InternRewardRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class RewardService {
    
    @Autowired
    private RewardRepository rewardRepository;
    
    @Autowired
    private InternRepository internRepository;
    
    @Autowired
    private InternRewardRepository internRewardRepository;

    @Transactional(readOnly = true)
    public List<RewardDTO> getAllRewardsForIntern(Long internId) {
        Intern intern = internRepository.findById(internId)
            .orElseThrow(() -> new InternNotFoundException("Intern not found with id: " + internId));
        
        List<Reward> allRewards = rewardRepository.findByIsActiveTrueOrderByRequiredAmountAsc();
        
        return allRewards.stream()
            .map(reward -> {
                RewardDTO dto = convertToDTO(reward);
                
                // Check if intern has unlocked this reward
                InternReward internReward = internRewardRepository
                    .findByInternAndReward(intern, reward)
                    .orElse(null);
                
                if (internReward != null) {
                    dto.setIsUnlocked(true);
                    dto.setUnlockedAt(internReward.getUnlockedAt());
                    dto.setIsClaimed(internReward.getIsClaimed());
                } else {
                    dto.setIsUnlocked(false);
                    dto.setIsClaimed(false);
                }
                
                return dto;
            })
            .collect(Collectors.toList());
    }

    public void checkAndUnlockRewards(Long internId) {
        Intern intern = internRepository.findById(internId)
            .orElseThrow(() -> new InternNotFoundException("Intern not found with id: " + internId));
        
        List<Reward> eligibleRewards = rewardRepository.findEligibleRewards(
            intern.getDonationsRaised(), 
            intern.getTotalReferrals()
        );
        
        for (Reward reward : eligibleRewards) {
            if (!internRewardRepository.existsByInternAndReward(intern, reward)) {
                InternReward internReward = new InternReward(intern, reward);
                internRewardRepository.save(internReward);
            }
        }
    }

    public InternReward claimReward(Long internId, Long rewardId) {
        Intern intern = internRepository.findById(internId)
            .orElseThrow(() -> new InternNotFoundException("Intern not found with id: " + internId));
        
        Reward reward = rewardRepository.findById(rewardId)
            .orElseThrow(() -> new RuntimeException("Reward not found with id: " + rewardId));
        
        InternReward internReward = internRewardRepository.findByInternAndReward(intern, reward)
            .orElseThrow(() -> new RuntimeException("Reward not unlocked for this intern"));
        
        internReward.setIsClaimed(true);
        return internRewardRepository.save(internReward);
    }

    @Transactional(readOnly = true)
    public List<RewardDTO> getUnclaimedRewards(Long internId) {
        Intern intern = internRepository.findById(internId)
            .orElseThrow(() -> new InternNotFoundException("Intern not found with id: " + internId));
        
        List<InternReward> unclaimedRewards = internRewardRepository.findUnclaimedRewardsByIntern(intern);
        
        return unclaimedRewards.stream()
            .map(internReward -> {
                RewardDTO dto = convertToDTO(internReward.getReward());
                dto.setIsUnlocked(true);
                dto.setUnlockedAt(internReward.getUnlockedAt());
                dto.setIsClaimed(false);
                return dto;
            })
            .collect(Collectors.toList());
    }

    private RewardDTO convertToDTO(Reward reward) {
        return new RewardDTO(
            reward.getId(),
            reward.getTitle(),
            reward.getDescription(),
            reward.getRequiredAmount(),
            reward.getRequiredReferrals(),
            reward.getType(),
            reward.getIconUrl()
        );
    }
    
    public List<RewardDTO> getAllRewards() {
        List<Reward> rewards = rewardRepository.findAll();
        return rewards.stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

}