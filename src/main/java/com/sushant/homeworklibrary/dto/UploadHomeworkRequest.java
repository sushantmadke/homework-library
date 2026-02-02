package com.sushant.homeworklibrary.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class UploadHomeworkRequest {

    private String title;
    private String description;
    private List<String> tags;
    private List<String> fileNames;
    private String userId;

}
