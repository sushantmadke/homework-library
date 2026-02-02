package com.sushant.homeworklibrary.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class SearchFilter {

    private String homeworkTitle;
    private String author;
    private List<String> tags;
    private String attachmentName;
}
