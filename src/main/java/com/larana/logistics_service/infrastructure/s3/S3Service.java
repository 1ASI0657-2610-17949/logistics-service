package com.larana.logistics_service.infrastructure.s3;

import org.springframework.stereotype.Service;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.PutObjectRequest;
import software.amazon.awssdk.core.sync.RequestBody;

import java.util.UUID;

@Service
public class S3Service {

    private final S3Client s3Client;
    private final String bucketName = "alimenta-evidences-bucket"; // Dummy or configured

    public S3Service() {
        // Normally, credentials and region are configured via properties
        // This is a dummy initialized client for Sprint 2
        this.s3Client = S3Client.builder().build();
    }

    public String uploadEvidence(byte[] fileData, String contentType) {
        String key = UUID.randomUUID().toString() + ".jpg";
        
        PutObjectRequest putOb = PutObjectRequest.builder()
                .bucket(bucketName)
                .key(key)
                .contentType(contentType)
                .build();

        // Uncomment to execute real upload:
        // s3Client.putObject(putOb, RequestBody.fromBytes(fileData));
        
        System.out.println("Dummy S3 Upload to bucket: " + bucketName + " with key: " + key);
        return "https://" + bucketName + ".s3.amazonaws.com/" + key;
    }
}
