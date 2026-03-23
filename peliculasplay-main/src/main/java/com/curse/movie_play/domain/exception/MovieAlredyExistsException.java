package com.curse.movie_play.domain.exception;

public class MovieAlredyExistsException extends RuntimeException {
    public MovieAlredyExistsException(String movieTitle) {
        super("Movie already exists: " + movieTitle);
    }

}
