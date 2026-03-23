package com.curse.movie_play.domain.repository;

import java.util.List;
import com.curse.movie_play.domain.dto.MovieDto;
import com.curse.movie_play.domain.dto.UpdateMovieDto;

public interface MovieRepository {
    List<MovieDto> getAll();
    MovieDto getById(long id);
    MovieDto save(MovieDto movieDto);
    MovieDto update(long id,UpdateMovieDto updateMovieDto);
    void delete(long id);

}
