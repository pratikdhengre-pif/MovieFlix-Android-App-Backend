package com.movie_flix.backend.repository;

import com.movie_flix.backend.entity.Movie;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
import java.util.UUID;

public interface MovieRepository extends JpaRepository<Movie, UUID> {

    Optional<Movie> findByMovieId(Long movieId);
    void deleteByMovieId(Long movieId);

}

