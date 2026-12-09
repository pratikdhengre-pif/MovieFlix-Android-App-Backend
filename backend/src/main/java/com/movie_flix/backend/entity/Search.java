package com.movie_flix.backend.entity;

import jakarta.persistence.*;
import java.util.UUID;

@Entity
@Table(name = "searches")
public class Search {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "search_term", unique = true, nullable = false)
    private String searchTerm;

    @Column(name = "count")
    private Integer count = 1;

    public Search() {
    }

    public UUID getId() {
        return id;
    }

    public String getSearchTerm() {
        return searchTerm;
    }

    public void setSearchTerm(String searchTerm) {
        this.searchTerm = searchTerm;
    }

    public Integer getCount() {
        return count;
    }

    public void setCount(Integer count) {
        this.count = count;
    }
}

