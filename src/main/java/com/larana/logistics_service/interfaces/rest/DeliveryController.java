package com.larana.logistics_service.interfaces.rest;

import com.larana.logistics_service.domain.model.aggregates.DeliveryRecord;
import com.larana.logistics_service.infrastructure.persistence.jpa.repositories.DeliveryRecordRepository;
import com.larana.logistics_service.infrastructure.s3.S3Service;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;

@RestController
@RequestMapping("/api/v1/logistics")
public class DeliveryController {

    private final DeliveryRecordRepository deliveryRepository;
    private final S3Service s3Service;

    public DeliveryController(DeliveryRecordRepository deliveryRepository, S3Service s3Service) {
        this.deliveryRepository = deliveryRepository;
        this.s3Service = s3Service;
    }

    @PostMapping("/deliveries")
    public ResponseEntity<DeliveryRecord> initializeDelivery(@RequestParam Long donationId, @RequestParam Long ngoId) {
        DeliveryRecord record = new DeliveryRecord(donationId, ngoId);
        return ResponseEntity.ok(deliveryRepository.save(record));
    }

    @PostMapping("/deliveries/{id}/confirm-pickup")
    public ResponseEntity<DeliveryRecord> confirmPickUp(@PathVariable Long id, @RequestParam String qrToken) {
        DeliveryRecord record = deliveryRepository.findById(id).orElseThrow();
        record.confirmPickUp(qrToken);
        return ResponseEntity.ok(deliveryRepository.save(record));
    }

    @PostMapping("/deliveries/{id}/upload-evidence")
    public ResponseEntity<DeliveryRecord> uploadEvidence(@PathVariable Long id, @RequestParam("file") MultipartFile file) throws IOException {
        DeliveryRecord record = deliveryRepository.findById(id).orElseThrow();
        String url = s3Service.uploadEvidence(file.getBytes(), file.getContentType());
        record.completeDelivery(url);
        return ResponseEntity.ok(deliveryRepository.save(record));
    }
}
