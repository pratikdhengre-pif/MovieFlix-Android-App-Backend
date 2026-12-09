package com.movie_flix.backend.controller;

import com.movie_flix.backend.entity.Movie;
import com.movie_flix.backend.service.MovieService;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;

import java.util.List;

@RestController
@RequestMapping("/api/movies")
public class MovieController {

    private final MovieService movieService;

    public MovieController(MovieService movieService) {
        this.movieService = movieService;
    }


    @PostMapping
    public ResponseEntity<Movie> saveMovie(
            @RequestBody Movie movie) {

        Movie savedMovie = movieService.saveMovie(movie);

        return ResponseEntity.ok(savedMovie);
    }


    @GetMapping("/getAllMovies")
    public ResponseEntity<List<Movie>> getAllMovies() {

        return ResponseEntity.ok(
                movieService.getAllMovies()
        );
    }


    @GetMapping("/{movieId}")
    public ResponseEntity<Movie> getMovieById(
            @PathVariable Long movieId) {

        Movie movie = movieService.getMovieById(movieId);

        if (movie == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(movie);
    }

    @DeleteMapping("/{movieId}")
    public ResponseEntity<Void> deleteMovie(
            @PathVariable Long movieId) {

        movieService.deleteMovieByMovieId(movieId);
        return ResponseEntity.noContent().build();
    }
}
