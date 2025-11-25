package com.unais.movireviewapi.mapper;

import com.unais.movireviewapi.dto.MovieRequest;
import com.unais.movireviewapi.dto.MovieResponse;
import com.unais.movireviewapi.model.Movie;
import com.unais.movireviewapi.model.Rating;
import org.springframework.stereotype.Component;

import java.util.Collections;

@Component
public class MovieMapper {
    private RatingMapper ratingMapper;
    public Movie toMovie(MovieRequest movieRequest) {
        return Movie.builder()
                .movieCode(movieRequest.movieCode())
                .title(movieRequest.title())
                .director(movieRequest.director())
                .releaseYear(movieRequest.releaseYear())
                .build();


    }
    public MovieResponse toMovieResponse(Movie movie) {
       return new MovieResponse(
               movie.getId(),
        movie.getMovieCode(),
        movie.getTitle(),
        movie.getDirector(),
        movie.getReleaseYear(),
               Collections.singletonList(ratingMapper.mapToRatingResponse((Rating) movie.getRatings()))
       );
    }
}
