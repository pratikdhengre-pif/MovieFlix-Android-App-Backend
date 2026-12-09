package com.movie_flix.backend.repository;

import com.movie_flix.backend.entity.Search;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
import java.util.UUID;

public interface SearchRepository extends JpaRepository<Search, UUID> {

    Optional<Search> findBySearchTerm(String searchTerm);

}
