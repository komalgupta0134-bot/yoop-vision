
Yoop Vision - Sample Spring Boot project
---------------------------------------
This project implements the Movies and Ratings APIs per the acceptance criteria.

Key endpoints:
- POST /movies                -> createMovie(Movie movie)
- GET  /movies                -> getAllMovies()
- GET  /movies/search?genre=  -> searchMoviesByGenre(String genre)
- POST /movies/{id}/ratings   -> addRating to a movie
- POST /ratings               -> createRating(Rating rating) (rating.movie.id must be provided)
- GET  /ratings               -> getRatings()

Run:
- Use `mvn spring-boot:run` from project root (requires Maven and Java 17+).
- H2 console available at /h2-console (jdbc url: jdbc:h2:mem:yoopdb)
