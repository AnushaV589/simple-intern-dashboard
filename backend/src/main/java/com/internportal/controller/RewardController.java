package com.internportal.controller;

import com.internportal.dto.RewardDTO;
import com.internportal.entity.InternReward;
import com.internportal.service.RewardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/rewards")
@CrossOrigin(origins = "http://localhost:5173")
public class RewardController {
    
    @Autowired
    private RewardService rewardService;

    @GetMapping("/intern/{internId}")
    public ResponseEntity<List<RewardDTO>> getRewardsForIntern(@PathVariable Long internId) {
        try {
            List<RewardDTO> rewards = rewardService.getAllRewardsForIntern(internId);
            return ResponseEntity.ok(rewards);
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/intern/{internId}/unclaimed")
    public ResponseEntity<List<RewardDTO>> getUnclaimedRewards(@PathVariable Long internId) {
        try {
            List<RewardDTO> rewards = rewardService.getUnclaimedRewards(internId);
            return ResponseEntity.ok(rewards);
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping("/intern/{internId}/claim/{rewardId}")
    public ResponseEntity<InternReward> claimReward(@PathVariable Long internId, @PathVariable Long rewardId) {
        try {
            InternReward claimedReward = rewardService.claimReward(internId, rewardId);
            return ResponseEntity.ok(claimedReward);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @PostMapping("/intern/{internId}/check-unlocks")
    public ResponseEntity<Void> checkAndUnlockRewards(@PathVariable Long internId) {
        try {
            rewardService.checkAndUnlockRewards(internId);
            return ResponseEntity.ok().build();
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }
    
    @GetMapping
    public ResponseEntity<List<RewardDTO>> getAllRewards() {
        try {
            List<RewardDTO> rewards = rewardService.getAllRewards(); // <-- make sure this method exists
            return ResponseEntity.ok(rewards);
        } catch (Exception e) {
            return ResponseEntity.internalServerError().build();
        }
    }

}