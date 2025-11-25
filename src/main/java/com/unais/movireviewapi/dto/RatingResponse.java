package com.unais.movireviewapi.dto;

import com.unais.movireviewapi.model.Movie;
import jakarta.persistence.ManyToOne;

public record RatingResponse(
         Long id,
         String reviewerName,
         Integer score ,
         String reviewText
) {
}
