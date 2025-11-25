package com.unais.movireviewapi.dto;

import com.unais.movireviewapi.model.Rating;

import java.util.List;

public record MovieResponse(
         Long id,
         String movieCode,
         String title,
         String director,
         Integer releaseYear,
         List<RatingResponse> ratings
) {
}
