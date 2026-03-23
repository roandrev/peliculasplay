package com.curse.movie_play.persistence.mapper;

import org.mapstruct.Named;

public class StateMapper { 

    @Named("stringToState")
    public static boolean stringToState(String estado) {
        return "D".equalsIgnoreCase(estado);
    }

    @Named("stateToString")
    public static String stateToString(boolean estado) {
        return estado ? "D" : "N";
    }

}
