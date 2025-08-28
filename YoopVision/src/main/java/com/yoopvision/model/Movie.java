
package com.yoopvision.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "movies")
public class Movie {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String name;

    private int averageCriticRating;

    private String genre;

    @OneToMany(mappedBy = "movie", cascade = CascadeType.ALL)
    @JsonIgnoreProperties("movie")
    private List<Rating> ratings = new ArrayList<>();

    public Movie() { }

    public Movie(String name, String genre) {
        this.name = name;
        this.genre = genre;
        this.averageCriticRating = 0;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getAverageCriticRating() { return averageCriticRating; }
    public void setAverageCriticRating(int averageCriticRating) { this.averageCriticRating = averageCriticRating; }

    public String getGenre() { return genre; }
    public void setGenre(String genre) { this.genre = genre; }

    public List<Rating> getRatings() { return ratings; }
    public void setRatings(List<Rating> ratings) { this.ratings = ratings; }

    public void addRating(Rating rating) {
        ratings.add(rating);
        rating.setMovie(this);
        // update average
        updateAverage();
    }

    public void updateAverage() {
        if (ratings.isEmpty()) {
            this.averageCriticRating = 0;
            return;
        }
        int sum = 0;
        for (Rating r : ratings) sum += r.getCriticRating();
        this.averageCriticRating = sum / ratings.size();
    }
}
