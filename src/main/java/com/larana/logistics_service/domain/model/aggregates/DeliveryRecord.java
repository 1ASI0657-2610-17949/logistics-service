package com.larana.logistics_service.domain.model.aggregates;

import com.larana.logistics_service.domain.model.valueobjects.DeliveryStatus;
import jakarta.persistence.*;
import java.util.UUID;

@Entity
public class DeliveryRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long donationId;
    private Long ngoId;
    
    private String qrToken;
    private String evidenceUrl;

    @Enumerated(EnumType.STRING)
    private DeliveryStatus status;

    public DeliveryRecord() {}

    public DeliveryRecord(Long donationId, Long ngoId) {
        this.donationId = donationId;
        this.ngoId = ngoId;
        this.status = DeliveryStatus.PENDING;
        this.qrToken = UUID.randomUUID().toString();
    }

    public void confirmPickUp(String tokenScanned) {
        if (this.qrToken.equals(tokenScanned)) {
            this.status = DeliveryStatus.PICKED_UP;
        } else {
            throw new IllegalArgumentException("Invalid QR Token");
        }
    }

    public void completeDelivery(String evidenceUrl) {
        this.evidenceUrl = evidenceUrl;
        this.status = DeliveryStatus.DELIVERED;
    }

    // Getters
    public Long getId() { return id; }
    public Long getDonationId() { return donationId; }
    public Long getNgoId() { return ngoId; }
    public String getQrToken() { return qrToken; }
    public String getEvidenceUrl() { return evidenceUrl; }
    public DeliveryStatus getStatus() { return status; }
}
