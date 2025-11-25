package com.unais.movireviewapi.dto;

public record RatingRequest(
        String reviewerName,
        Integer score ,
        String reviewText
) {
}
