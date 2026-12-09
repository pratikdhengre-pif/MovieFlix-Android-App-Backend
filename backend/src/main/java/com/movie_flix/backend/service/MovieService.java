package com.movie_flix.backend.service;

import com.movie_flix.backend.entity.Movie;
import com.movie_flix.backend.repository.MovieRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class MovieService {

    private final MovieRepository movieRepository;

    public MovieService(MovieRepository movieRepository) {
        this.movieRepository = movieRepository;
    }

    public Movie saveMovie(Movie movie) {

        return movieRepository.findByMovieId(movie.getMovieId())
                              .orElseGet(() -> movieRepository.save(movie));
    }

    public List<Movie> getAllMovies() {
        return movieRepository.findAll();
    }

    public Movie getMovieById(Long movieId) {
        return movieRepository.findByMovieId(movieId)
                              .orElse(null);
    }

    @Transactional
    public void deleteMovieByMovieId(Long movieId) {
        movieRepository.deleteByMovieId(movieId);
    }
}
