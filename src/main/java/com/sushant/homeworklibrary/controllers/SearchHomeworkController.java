package com.sushant.homeworklibrary.controllers;

import com.sushant.homeworklibrary.dto.SearchFilter;
import com.sushant.homeworklibrary.models.HomeworkDocument;
import com.sushant.homeworklibrary.service.SearchService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1/search")
public class SearchHomeworkController {

    private final SearchService searchService;

    public SearchHomeworkController(SearchService searchService) {
        this.searchService = searchService;
    }

    @PostMapping("/homework")
    public ResponseEntity<List<HomeworkDocument>> search(@RequestBody SearchFilter searchFilter) throws IOException {

        List<HomeworkDocument> documents = searchService.search(searchFilter);
        return ResponseEntity.ok(documents);

    }

    @GetMapping("/all")
    public ResponseEntity<List<HomeworkDocument>> searchAll() throws IOException {
        List<HomeworkDocument> documents = searchService.searchAll();
        return ResponseEntity.of(Optional.ofNullable(documents));
    }

}
