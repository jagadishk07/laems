package com.school.little.service;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import software.amazon.awssdk.core.sync.RequestBody;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.PutObjectRequest;

@Service
public class S3Service {

    private final S3Client s3Client;
    private final String bucketName = "your-school-papers-bucket";

    public S3Service(S3Client s3Client) {
        this.s3Client = s3Client;
    }

    public String uploadPaper(MultipartFile file, String subject) throws Exception {
        String key = "question-papers/" + subject + "/" + file.getOriginalFilename();
        
        s3Client.putObject(PutObjectRequest.builder()
                .bucket(bucketName)
                .key(key)
                .build(), 
                RequestBody.fromBytes(file.getBytes()));

        return "Successfully uploaded to: " + key;
    }
}
