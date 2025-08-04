package com.internportal.controller;

import com.internportal.dto.InternDTO;
import com.internportal.dto.DashboardStatsDTO;
import com.internportal.dto.LeaderboardDTO;
import com.internportal.service.InternService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/interns")
@CrossOrigin(origins = "http://localhost:5173") // Allow frontend access
public class InternController {

    @Autowired
    private InternService internService;

    // Register a new intern
    @PostMapping("/register")
    public ResponseEntity<InternDTO> registerIntern(@RequestBody RegisterRequest request) {
        try {
            InternDTO intern = internService.createIntern(request.getName(), request.getEmail());
            return ResponseEntity.ok(intern);
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.badRequest().build();
        }
    }

    // Get intern by ID
    @GetMapping("/{id}")
    public ResponseEntity<InternDTO> getIntern(@PathVariable Long id) {
        try {
            InternDTO intern = internService.getInternById(id);
            return ResponseEntity.ok(intern);
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.notFound().build();
        }
    }

    // Get intern by email
    @GetMapping("/email/{email}")
    public ResponseEntity<InternDTO> getInternByEmail(@PathVariable String email) {
        try {
            InternDTO intern = internService.getInternByEmail(email);
            return ResponseEntity.ok(intern);
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.notFound().build();
        }
    }

    // Dashboard stats for a specific intern
    @GetMapping("/{id}/dashboard")
    public ResponseEntity<DashboardStatsDTO> getDashboardStats(@PathVariable Long id) {
        try {
            DashboardStatsDTO stats = internService.getDashboardStats(id);
            return ResponseEntity.ok(stats);
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.notFound().build();
        }
    }

    // Leaderboard for all interns
    @GetMapping("/leaderboard")
    public ResponseEntity<List<LeaderboardDTO>> getLeaderboard() {
        try {
            List<LeaderboardDTO> leaderboard = internService.getLeaderboard();
            return ResponseEntity.ok(leaderboard);
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.internalServerError().build();
        }
    }

    // Update donation amount for an intern
    @PutMapping("/{id}/donations")
    public ResponseEntity<InternDTO> updateDonations(@PathVariable Long id, @RequestBody UpdateDonationRequest request) {
        try {
            InternDTO intern = internService.updateInternDonations(id, request.getAmount());
            return ResponseEntity.ok(intern);
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.notFound().build();
        }
    }

    // Static inner classes for request bodies
    public static class RegisterRequest {
        private String name;
        private String email;

        public String getName() { return name; }
        public void setName(String name) { this.name = name; }

        public String getEmail() { return email; }
        public void setEmail(String email) { this.email = email; }
    }

    public static class UpdateDonationRequest {
        private Double amount;

        public Double getAmount() { return amount; }
        public void setAmount(Double amount) { this.amount = amount; }
    }
    
    @GetMapping
    public ResponseEntity<List<InternDTO>> getAllInterns() {
        try {
            List<InternDTO> interns = internService.getAllInterns();
            return ResponseEntity.ok(interns);
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.internalServerError().build();
        }
    }

}
