package com.unais.movireviewapi.mapper;

import com.unais.movireviewapi.dto.RatingRequest;
import com.unais.movireviewapi.dto.RatingResponse;
import com.unais.movireviewapi.model.Rating;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class RatingMapper {
    public Rating mapToRating(RatingRequest r){
        return Rating.builder()
                .build();
    }

    public RatingResponse mapToRatingResponse(Rating r){
        return new RatingResponse(
                r.getId(),
                r.getReviewerName(),
                r.getScore(),
                r.getReviewText()
        );
    }
}
