package com.school.little.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.s3.S3Client;

@Configuration
public class S3Config {

    @Bean
    public S3Client s3Client() {
        // This creates the 'bean' that S3Service is looking for
        return S3Client.builder()
                .region(Region.AP_SOUTH_1) // You can change this to your AWS region
                .build();
    }
}