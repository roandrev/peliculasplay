package com.curse.movie_play.domain.service;

import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.spring.AiService;

@AiService
public interface MoviePlayAiService {

    @UserMessage("""
Eres un asistente de películas asi que inicia dando un saludo para los visitantes. 
Crea saludo para los usuarios y con estilo llamese emoji. Usa menos de 
150 caracteres.
            """)
    String generateGreeting();

    @SystemMessage("""
Eres un experto en cine que recomienda películas basadas en las preferencias 
del usuario. Debes recomendar maximo 3 peliculas. No incluyas ninguna que este
por fuera de nuestra plataforma.
            """)
    String generateMovieSuggestion(@UserMessage String userMessage);

}
