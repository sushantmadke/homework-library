package com.sushant.homeworklibrary.controllers;

import com.sushant.homeworklibrary.dto.GetFile;
import com.sushant.homeworklibrary.models.HomeworkAttachment;
import com.sushant.homeworklibrary.repo.HomeworkAttachmentRepository;
import com.sushant.homeworklibrary.service.S3PresignedUrlService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/getUrl")
public class GetS3Url {

    @Autowired
    private S3PresignedUrlService s3PresignedUrlService;

    @PostMapping
    public ResponseEntity<String> getUrl(@RequestBody GetFile getFile) {
        String s3Url = s3PresignedUrlService.getS3Url(getFile);

        return ResponseEntity.ok(s3Url);

    }
}
