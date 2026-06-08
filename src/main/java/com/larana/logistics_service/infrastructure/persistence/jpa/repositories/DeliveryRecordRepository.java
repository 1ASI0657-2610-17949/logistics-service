package com.larana.logistics_service.infrastructure.persistence.jpa.repositories;

import com.larana.logistics_service.domain.model.aggregates.DeliveryRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface DeliveryRecordRepository extends JpaRepository<DeliveryRecord, Long> {
    Optional<DeliveryRecord> findByDonationId(Long donationId);
}
