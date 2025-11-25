package com.unais.movireviewapi.repository;

import com.unais.movireviewapi.model.Movie;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Collection;
import java.util.List;

public interface MovieRepository extends JpaRepository<Movie, Integer> {
    Movie findMoviesByMovieCode(String movieCode);

}
