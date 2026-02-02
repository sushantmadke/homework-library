package com.sushant.homeworklibrary.service;

import co.elastic.clients.elasticsearch.ElasticsearchClient;
import com.sushant.homeworklibrary.exceptions.IndexingFailure;
import com.sushant.homeworklibrary.models.HomeworkDocument;
import org.springframework.stereotype.Service;

import java.io.IOException;

@Service
public class IndexService {

    private final ElasticsearchClient elasticsearchClient;


    public IndexService(ElasticsearchClient elasticsearchClient) {
        this.elasticsearchClient = elasticsearchClient;
    }

    public String index(HomeworkDocument homeworkDocument) {

        try {
            elasticsearchClient.index(i -> i
                    .index("homework")
                    .id(homeworkDocument.getHomeworkId().toString())
                    .document(homeworkDocument));
        } catch (IOException e) {
            throw new IndexingFailure("Indexing failed");
        }

        return "Indexing successful";

    }
}
