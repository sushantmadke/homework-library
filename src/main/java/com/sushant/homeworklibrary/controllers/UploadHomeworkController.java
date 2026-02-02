package com.sushant.homeworklibrary.controllers;

import com.sushant.homeworklibrary.dto.UploadHomeworkRequest;
import com.sushant.homeworklibrary.service.UploadService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/upload")
public class UploadHomeworkController {

    @Autowired
    private UploadService uploadService;

    @PostMapping("/homework")
    public ResponseEntity<List<String>> upload(@RequestBody UploadHomeworkRequest uploadHomeworkRequest) {

        List<String> generatedUrls = this.uploadService.upload(uploadHomeworkRequest);

        return ResponseEntity.ok(generatedUrls);

    }
}
