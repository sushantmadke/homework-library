package com.sushant.homeworklibrary.service;

import com.sushant.homeworklibrary.dto.GetFile;
import com.sushant.homeworklibrary.models.HomeworkAttachment;
import com.sushant.homeworklibrary.repo.HomeworkAttachmentRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;
import software.amazon.awssdk.services.s3.model.PutObjectRequest;
import software.amazon.awssdk.services.s3.presigner.S3Presigner;
import software.amazon.awssdk.services.s3.presigner.model.PresignedPutObjectRequest;
import software.amazon.awssdk.services.s3.presigner.model.PutObjectPresignRequest;

import java.time.Duration;

@Service
public class S3PresignedUrlService {

    private final S3Presigner s3Presigner;
    private final HomeworkAttachmentRepository attachmentRepository;

    @Value("${aws.s3.bucket}")
    private String bucket;

    public S3PresignedUrlService(S3Presigner s3Presigner, HomeworkAttachmentRepository attachmentRepository) {
        this.s3Presigner = s3Presigner;
        this.attachmentRepository = attachmentRepository;
    }

    public String generateUploadUrl(String objectKey) {
        PutObjectRequest objectRequest = PutObjectRequest.builder()
                .bucket(bucket)
                .key(objectKey)
                .contentType("application/pdf")
                .build();

        PutObjectPresignRequest presignRequest =
                PutObjectPresignRequest.builder()
                        .signatureDuration(Duration.ofMinutes(10))
                        .putObjectRequest(objectRequest)
                        .build();


        PresignedPutObjectRequest presignedRequest =
                this.s3Presigner.presignPutObject(presignRequest);


        return presignedRequest.url().toString();
    }

    public String getS3Url(GetFile getFile) {

        HomeworkAttachment attachment =
                attachmentRepository
                        .findByFileNameAndHomework_HomeworkId(getFile.getFileName(),
                                Long.valueOf(getFile.getHomeworkId())
                                )
                        .orElseThrow(() -> new RuntimeException("Attachment not found"));

        return attachment.getS3Key();

    }
}
