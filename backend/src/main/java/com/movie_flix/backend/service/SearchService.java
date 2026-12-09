package com.movie_flix.backend.service;

import com.movie_flix.backend.entity.Search;
import com.movie_flix.backend.repository.SearchRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class SearchService {

    private final SearchRepository searchRepository;

    public SearchService(SearchRepository searchRepository) {
        this.searchRepository = searchRepository;
    }


    @Transactional
    public Search saveSearch(String searchTerm) {

        Search search = searchRepository
                .findBySearchTerm(searchTerm)
                .orElse(null);

        if (search == null) {

            search = new Search();
            search.setSearchTerm(searchTerm);
            search.setCount(1);

        } else {

            search.setCount(search.getCount() + 1);

        }

        return searchRepository.save(search);
    }

    public List<Search> getAllSearches() {
        return searchRepository.findAll();
    }
}
