package com.curse.movie_play.persistence.mapper;

import com.curse.movie_play.domain.Genre;
import org.mapstruct.Named;

public class GenreMapper {
    
    @Named("stringToGenre")
    public static Genre stringToGenre(String genero) {
        if(genero==null) {
            return null;
        }

        return switch (genero.toUpperCase()) {
            case "ACCION" -> Genre.ACTION;
            case "COMEDIA" -> Genre.COMEDY;
            case "DRAMA" -> Genre.DRAMA;
            case "TERROR" -> Genre.HORROR;
            case "SCI_FI" -> Genre.SCI_FI;
            case "ROMANCE" -> Genre.ROMANCE;
            case "THRILLER" -> Genre.THRILLER;
            
            case "FANTASIA" -> Genre.FANTASY;
            case "ANIMADA" -> Genre.ANIMATION;
            case "DOCUMENTARY" -> Genre.DOCUMENTARY;
            default -> null;
        };
    }

    @Named("genreToString")
    public static String genreToString(Genre genre) {
        if(genre==null) {
            return null;
        }

        return switch (genre) {
            case ACTION -> "ACCION";
            case COMEDY -> "COMEDIA";
            case DRAMA -> "DRAMA";
            case HORROR -> "TERROR";
            case SCI_FI -> "SCI_FI";
            case ROMANCE -> "ROMANCE";
            case THRILLER -> "THRILLER";
            case FANTASY -> "FANTASIA";
            case ANIMATION -> "ANIMADA";
            case DOCUMENTARY -> "DOCUMENTARY";
        };
    }

}
