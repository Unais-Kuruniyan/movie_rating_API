package com.unais.movireviewapi.model;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class Movie {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String movieCode;
    private String title;
    private String director;
    private Integer releaseYear;

    @OneToMany(mappedBy = "movie")
    private List<Rating> ratings=new ArrayList<>();
}
