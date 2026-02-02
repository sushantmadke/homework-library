/*
package com.sushant.homeworklibrary.controllers;

import co.elastic.clients.elasticsearch.ElasticsearchClient;
import com.sushant.homeworklibrary.models.HomeworkDocument;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;

@RestController
@RequestMapping("/api/v1/index")
public class IndexController {



    public IndexController(ElasticsearchClient elasticsearchClient) {
        this.elasticsearchClient = elasticsearchClient;
    }

    @PostMapping("/homework")
    public void indexHomework(@RequestBody HomeworkDocument homeworkDocument) throws IOException {

        elasticsearchClient.index(i -> i
                .index("homework")
                .id(homeworkDocument.getHomeworkId().toString())
                .document(homeworkDocument));
    }
}
*/
