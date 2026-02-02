package com.sushant.homeworklibrary.service;

import co.elastic.clients.elasticsearch.ElasticsearchClient;
import co.elastic.clients.elasticsearch._types.FieldValue;
import co.elastic.clients.elasticsearch.core.SearchResponse;
import com.sushant.homeworklibrary.dto.SearchFilter;
import com.sushant.homeworklibrary.models.HomeworkDocument;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.List;

@Service
public class SearchService {

    private final ElasticsearchClient elasticsearchClient;

    public SearchService(ElasticsearchClient elasticsearchClient) {
        this.elasticsearchClient = elasticsearchClient;
    }

    public List<HomeworkDocument> search(SearchFilter searchFilter) throws IOException {

        SearchResponse<HomeworkDocument> response =
                elasticsearchClient.search(s -> s
                                .index("homework")
                                .query(q -> q.bool(b -> {

                                    if (searchFilter.getHomeworkTitle() != null) {
                                        b.must(m -> m.match(t ->
                                                t.field("title")
                                                        .query(searchFilter.getHomeworkTitle())
                                        ));
                                    }

                                    if (searchFilter.getAuthor() != null) {
                                        b.must(m -> m.match(t ->
                                                t.field("author")
                                                        .query(searchFilter.getAuthor())
                                        ));
                                    }

                                    if(searchFilter.getTags() != null && !searchFilter.getTags().isEmpty()) {
                                        b.filter(f -> f.terms(t ->
                                                t.field("tags.keyword")
                                                        .terms(v -> v.value(
                                                                searchFilter.getTags().stream().map(FieldValue::of).toList()
                                                        ))));

                                    }

                                    return b;
                                })),
                        HomeworkDocument.class
                );

        return response.hits().hits()
                .stream()
                .map(hit -> hit.source())
                .toList();



    }

    public List<HomeworkDocument> searchAll() throws IOException {

        SearchResponse<HomeworkDocument> response = elasticsearchClient.search(s -> s.index("homework"), HomeworkDocument.class);

        return response.hits().hits()
                .stream()
                .map(hit -> hit.source())
                .toList();


    }
}
