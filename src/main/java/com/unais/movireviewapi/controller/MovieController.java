package com.unais.movireviewapi.controller;

import com.unais.movireviewapi.dto.MovieRequest;
import com.unais.movireviewapi.dto.MovieResponse;
import com.unais.movireviewapi.model.Movie;
import com.unais.movireviewapi.service.MovieService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class MovieController {
    private final MovieService movieService;

    public MovieController(MovieService movieService) {
        this.movieService = movieService;
    }

    @PostMapping("/movie")
    public Movie addMovie(@RequestBody MovieRequest movieRequest) {
        return movieService.addMovie(movieRequest);

    }

    @GetMapping("/movies/{movieCode}")
    public MovieResponse getMovie(@PathVariable(value = "movieCode" ,required = false) String movieCode) {
       return movieService.getMovie(movieCode);
    }
}
