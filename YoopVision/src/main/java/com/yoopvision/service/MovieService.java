
package com.yoopvision.service;

import com.yoopvision.model.Movie;
import com.yoopvision.model.Rating;
import com.yoopvision.repository.MovieRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class MovieService {

    private final MovieRepository movieRepository;

    public MovieService(MovieRepository movieRepository) {
        this.movieRepository = movieRepository;
    }

    @Transactional
    public Movie createMovie(Movie movie) {
        Optional<Movie> existing = movieRepository.findByName(movie.getName());
        if (existing.isPresent()) {
            throw new IllegalArgumentException("Movie with name already exists: " + movie.getName());
        }
        movie.setAverageCriticRating(0);
        return movieRepository.save(movie);
    }

    public List<Movie> getAllMovies() {
        return movieRepository.findAll();
    }

    public List<Movie> searchMoviesByGenre(String genre) {
        return movieRepository.findByGenreIgnoreCase(genre);
    }

    @Transactional
    public Movie addRatingToMovie(Long movieId, Rating rating) {
        Movie movie = movieRepository.findById(movieId).orElseThrow(() -> new IllegalArgumentException("Movie not found: " + movieId));
        movie.addRating(rating);
        return movieRepository.save(movie);
    }
}
