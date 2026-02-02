package com.sushant.homeworklibrary.service;

import com.sushant.homeworklibrary.dto.UploadHomeworkRequest;
import com.sushant.homeworklibrary.exceptions.UserNotFoundException;
import com.sushant.homeworklibrary.models.Homework;
import com.sushant.homeworklibrary.models.HomeworkAttachment;
import com.sushant.homeworklibrary.models.HomeworkDocument;
import com.sushant.homeworklibrary.models.User;
import com.sushant.homeworklibrary.repo.HomeworkAttachmentRepository;
import com.sushant.homeworklibrary.repo.HomeworkRepository;
import com.sushant.homeworklibrary.repo.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class UploadService {

    @Autowired
    private UserRepository userRepository;
    @Autowired
    private HomeworkRepository homeworkRepository;
    @Autowired
    private HomeworkAttachmentRepository homeworkAttachmentRepository;
    @Autowired
    private S3PresignedUrlService s3PresignedUrlService;
    @Autowired
    private IndexService indexService;

    public List<String> upload(UploadHomeworkRequest request) {

        // Get the User info first
        Optional<User> optionalUser = userRepository.findById(Long.valueOf(request.getUserId()));
        Homework homework = new Homework();
        if(optionalUser.isPresent()) {
            User user = optionalUser.get();
            homework.setTitle(request.getTitle());
            homework.setDescription(request.getDescription());
            homework.setUser(user);

            homeworkRepository.save(homework);
        } else {
            System.out.println("User not found in the system");
            throw new UserNotFoundException("User Not Found");
        }

        // once Homework details are saved, generate presigned url
        List<String> fileNames = request.getFileNames();
        List<String> generatedUrls = new ArrayList<>();
        for (String fileName: fileNames) {

            String key = "homework/" + homework.getHomeworkId() + "/" + fileName;
            String generatedUploadUrl = s3PresignedUrlService.generateUploadUrl(key);

            HomeworkAttachment homeworkAttachment = new HomeworkAttachment();
            homeworkAttachment.setHomework(homework);
            homeworkAttachment.setS3Key(key);
            homeworkAttachment.setFileName(fileName);
            homeworkAttachmentRepository.save(homeworkAttachment);
            generatedUrls.add(generatedUploadUrl);

        }
        return generatedUrls;

    }
}
