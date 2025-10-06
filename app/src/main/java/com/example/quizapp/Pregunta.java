package com.example.quizapp;

import java.util.List;

public class Pregunta {
    private String textoPregunta;
    private List<String> opciones;
    private int respuestaCorrecta; // Índice de la opción correcta en la lista 'opciones'

    public Pregunta(String textoPregunta, List<String> opciones, int respuestaCorrecta) {
        this.textoPregunta = textoPregunta;
        this.opciones = opciones;
        this.respuestaCorrecta = respuestaCorrecta;
    }

    public String getTextoPregunta() {
        return textoPregunta;
    }

    public List<String> getOpciones() {
        return opciones;
    }

    public int getRespuestaCorrecta() {
        return respuestaCorrecta;
    }
}
