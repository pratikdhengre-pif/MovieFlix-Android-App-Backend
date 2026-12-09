package com.movie_flix.backend.controller;


import com.movie_flix.backend.entity.Search;
import com.movie_flix.backend.service.SearchService;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;

import java.util.List;

@RestController
@RequestMapping("/api/searches")
public class SearchController {

    private final SearchService searchService;

    public SearchController(SearchService searchService) {
        this.searchService = searchService;
    }

    @PostMapping
    public ResponseEntity<Search> saveSearch(
            @RequestBody SearchRequest request) {

        Search search = searchService.saveSearch(
                request.searchTerm()
        );

        return ResponseEntity.ok(search);
    }

    @GetMapping("/getAllSearches")
    public ResponseEntity<List<Search>> getAllSearches() {

        return ResponseEntity.ok(
                searchService.getAllSearches()
        );
    }
}
