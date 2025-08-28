
package com.yoopvision.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;


@Entity
@Table(name = "ratings")
public class Rating {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private int criticRating;

    private String submitterName;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "movie_id")
    @JsonIgnoreProperties("ratings")
    private Movie movie;

    public Rating() { }

    public Rating(int criticRating, String submitterName, Movie movie) {
        this.criticRating = criticRating;
        this.submitterName = submitterName;
        this.movie = movie;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public int getCriticRating() { return criticRating; }
    public void setCriticRating(int criticRating) { this.criticRating = criticRating; }

    public String getSubmitterName() { return submitterName; }
    public void setSubmitterName(String submitterName) { this.submitterName = submitterName; }

    public Movie getMovie() { return movie; }
    public void setMovie(Movie movie) { this.movie = movie; }
}
