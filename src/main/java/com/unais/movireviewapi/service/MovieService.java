package com.unais.movireviewapi.service;

import com.unais.movireviewapi.dto.MovieRequest;
import com.unais.movireviewapi.dto.MovieResponse;
import com.unais.movireviewapi.mapper.MovieMapper;
import com.unais.movireviewapi.model.Movie;
import com.unais.movireviewapi.repository.MovieRepository;
import com.unais.movireviewapi.repository.RatingRepository;
import org.springframework.stereotype.Service;

@Service
public class MovieService {
    private final MovieRepository movieRepository;
    private final RatingRepository ratingRepository;
    private final MovieMapper movieMapper;
    public MovieService(MovieRepository movieRepository, RatingRepository ratingRepository, MovieMapper movieMapper) {
        this.movieRepository = movieRepository;
        this.ratingRepository = ratingRepository;
        this.movieMapper = movieMapper;
    }

    public Movie addMovie(MovieRequest movieRequest) {
        return movieRepository.save(movieMapper.toMovie(movieRequest));

    }

    public Movie findbyId(Integer movieId) {
        return movieRepository.findById(movieId).get();
    }


    public boolean getRatings(Integer movieId) {
        return ratingRepository.findAll().stream()
                .allMatch(movieId::equals);
    }

    public MovieResponse getMovie(String movieCode) {
        if (movieCode != null) {
           return movieMapper.toMovieResponse(movieRepository.findMoviesByMovieCode(movieCode));
        }else  {
            movieRepository.findAll();
        }
        return null;
    }
}
