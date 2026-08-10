package com.microservices.demo;

import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.GetObjectRequest;
import software.amazon.awssdk.services.s3.model.PutObjectRequest;

import java.nio.file.Path;

public class S3Demo {

    private static final String BUCKET_NAME = "ssr01-demo";

    public static void main(String[] args) {

        try(var s3Client = S3Client.builder().region(Region.US_EAST_1).build()) {

            //write
            var putRequest = PutObjectRequest.builder()
                    .bucket(BUCKET_NAME)
                    .key("public/hello.txt")
                    .build();

            s3Client.putObject(putRequest, Path.of("hello.txt"));

            //read
            var getRequest = GetObjectRequest.builder()
                    .bucket(BUCKET_NAME)
                    .key("public/02-aws.png")
                    .build();

            s3Client.getObject(getRequest, Path.of("aws.png"));
        }
    }

}
