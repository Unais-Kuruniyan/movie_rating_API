package com.unais.movireviewapi.repository;

import com.unais.movireviewapi.model.Rating;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RatingRepository extends JpaRepository<Rating, Integer> {
}
