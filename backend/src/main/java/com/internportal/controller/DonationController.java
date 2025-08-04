//package com.internportal.controller;
//
//import com.internportal.entity.Donation;
//import com.internportal.service.DonationService;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.List;
//
//@RestController
//@RequestMapping("/api/donations")
//@CrossOrigin(origins = "http://localhost:5173")
//public class DonationController {
//
//    @Autowired
//    private DonationService donationService;
//
//    @PostMapping("/intern/{internId}")
//    public ResponseEntity<Donation> createDonation(@PathVariable Long internId, @RequestBody CreateDonationRequest request) {
//        try {
//            Donation donation = donationService.createDonation(
//                internId,
//                request.getAmount(),
//                request.getDonorName(),
//                request.getDonorEmail()
//            );
//            return ResponseEntity.ok(donation);
//        } catch (Exception e) {
//            e.printStackTrace(); // for debugging
//            return ResponseEntity.internalServerError().build();
//        }
//    }
//
//    @GetMapping("/intern/{internId}")
//    public ResponseEntity<List<Donation>> getDonationsByIntern(@PathVariable Long internId) {
//        try {
//            List<Donation> donations = donationService.getDonationsByIntern(internId);
//            return ResponseEntity.ok(donations);
//        } catch (Exception e) {
//            e.printStackTrace(); // for debugging
//            return ResponseEntity.internalServerError().build();
//        }
//    }
//
//    @GetMapping("/intern/{internId}/total")
//    public ResponseEntity<Double> getTotalDonations(@PathVariable Long internId) {
//        try {
//            Double total = donationService.getTotalDonationsByIntern(internId);
//            return ResponseEntity.ok(total);
//        } catch (Exception e) {
//            e.printStackTrace(); // for debugging
//            return ResponseEntity.internalServerError().build();
//        }
//    }
//
//    @PutMapping("/{donationId}/status")
//    public ResponseEntity<Donation> updateDonationStatus(@PathVariable Long donationId, @RequestBody UpdateStatusRequest request) {
//        try {
//            Donation donation = donationService.processDonation(donationId, request.getStatus());
//            return ResponseEntity.ok(donation);
//        } catch (Exception e) {
//            e.printStackTrace(); // for debugging
//            return ResponseEntity.internalServerError().build();
//        }
//    }
//
//    // DTO classes for request bodies
//    public static class CreateDonationRequest {
//        private Double amount;
//        private String donorName;
//        private String donorEmail;
//
//        public Double getAmount() {
//            return amount;
//        }
//
//        public void setAmount(Double amount) {
//            this.amount = amount;
//        }
//
//        public String getDonorName() {
//            return donorName;
//        }
//
//        public void setDonorName(String donorName) {
//            this.donorName = donorName;
//        }
//
//        public String getDonorEmail() {
//            return donorEmail;
//        }
//
//        public void setDonorEmail(String donorEmail) {
//            this.donorEmail = donorEmail;
//        }
//    }
//
//    public static class UpdateStatusRequest {
//        private Donation.DonationStatus status;
//
//        public Donation.DonationStatus getStatus() {
//            return status;
//        }
//
//        public void setStatus(Donation.DonationStatus status) {
//            this.status = status;
//        }
//    }
//}


package com.internportal.controller;

import com.internportal.entity.Donation;
import com.internportal.service.DonationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/donations")
@CrossOrigin(origins = "http://localhost:5173")
public class DonationController {

    @Autowired
    private DonationService donationService;

    @PostMapping("/intern/{internId}")
    public ResponseEntity<Donation> createDonation(@PathVariable Long internId, @RequestBody CreateDonationRequest request) {
        try {
            Donation donation = donationService.createDonation(
                internId,
                request.getAmount(),
                request.getDonorName(),
                request.getDonorEmail()
            );
            return ResponseEntity.ok(donation);
        } catch (Exception e) {
            e.printStackTrace(); // debug
            return ResponseEntity.internalServerError().build();
        }
    }

    @GetMapping("/intern/{internId}")
    public ResponseEntity<List<Donation>> getDonationsByIntern(@PathVariable Long internId) {
        try {
            List<Donation> donations = donationService.getDonationsByIntern(internId);
            return ResponseEntity.ok(donations);
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.internalServerError().build();
        }
    }

    @GetMapping("/intern/{internId}/total")
    public ResponseEntity<Double> getTotalDonations(@PathVariable Long internId) {
        try {
            Double total = donationService.getTotalDonationsByIntern(internId);
            return ResponseEntity.ok(total);
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.internalServerError().build();
        }
    }

    @PutMapping("/{donationId}/status")
    public ResponseEntity<Donation> updateDonationStatus(@PathVariable Long donationId, @RequestBody UpdateStatusRequest request) {
        try {
            Donation donation = donationService.processDonation(donationId, request.getStatus());
            return ResponseEntity.ok(donation);
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.internalServerError().build();
        }
    }

    // DTO classes for request bodies
    public static class CreateDonationRequest {
        private Double amount;
        private String donorName;
        private String donorEmail;

        public Double getAmount() { return amount; }
        public void setAmount(Double amount) { this.amount = amount; }

        public String getDonorName() { return donorName; }
        public void setDonorName(String donorName) { this.donorName = donorName; }

        public String getDonorEmail() { return donorEmail; }
        public void setDonorEmail(String donorEmail) { this.donorEmail = donorEmail; }
    }

    public static class UpdateStatusRequest {
        private Donation.DonationStatus status;

        public Donation.DonationStatus getStatus() { return status; }
        public void setStatus(Donation.DonationStatus status) { this.status = status; }
    }
}

