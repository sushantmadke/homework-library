package com.sushant.homeworklibrary.models;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import lombok.Data;
import org.springframework.data.elasticsearch.annotations.Document;

import java.util.List;

@Data
@Document(indexName = "homework")
public class HomeworkDocument {

    @Id
    private Long homeworkId;
    private String title;
    private String author;


    private List<String> tags;
    private List<String> attachmentNames;
}
