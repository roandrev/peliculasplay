package com.curse.movie_play.domain.dto;
import java.time.LocalDate;

import com.curse.movie_play.domain.Genre;

public record MovieDto (
    Long id,
    String title,
    Integer duration,
    Genre genre,
    LocalDate releaseDate,
    Double rating,
    Boolean state
)
{
    
}
