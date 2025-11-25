package com.unais.movireviewapi.dto;

public record MovieRequest(
         String movieCode,
         String title,
         String director,
         Integer releaseYear,
         RatingRequest ratingRequest
) {
}
