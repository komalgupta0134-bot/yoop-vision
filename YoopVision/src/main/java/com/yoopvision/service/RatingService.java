
package com.yoopvision.service;

import com.yoopvision.model.Movie;
import com.yoopvision.model.Rating;
import com.yoopvision.repository.MovieRepository;
import com.yoopvision.repository.RatingRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class RatingService {

    private final RatingRepository ratingRepository;
    private final MovieRepository movieRepository;

    public RatingService(RatingRepository ratingRepository, MovieRepository movieRepository) {
        this.ratingRepository = ratingRepository;
        this.movieRepository = movieRepository;
    }

    @Transactional
    public Rating createRating(Rating rating) {
        if (rating.getMovie() == null || rating.getMovie().getId() == null) {
            throw new IllegalArgumentException("Rating must be associated with an existing movie (movie.id required).");
        }
        Movie movie = movieRepository.findById(rating.getMovie().getId())
                .orElseThrow(() -> new IllegalArgumentException("Movie not found: " + rating.getMovie().getId()));
        movie.addRating(rating);
        movieRepository.save(movie); // cascade will persist rating
        return rating;
    }

    public List<Rating> getRatings() {
        return ratingRepository.findAll();
    }
}
