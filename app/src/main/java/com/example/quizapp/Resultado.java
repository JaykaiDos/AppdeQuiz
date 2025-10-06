package com.example.quizapp;

import com.google.firebase.firestore.ServerTimestamp;
import java.util.Date;

public class Resultado {
    private String nombreUsuario;
    private int puntaje;
    private Date timestamp; // Para almacenar el tiempo y saber que tan rapido lo realizo para el ranking

    // Constructor vacío requerido para Firestore
    public Resultado() {}

    public Resultado(String nombreUsuario, int puntaje) {
        this.nombreUsuario = nombreUsuario;
        this.puntaje = puntaje;
        // Firestore asignará el timestamp del servidor - permitiendo obtener la hora y fecha exacta
    }

    public String getNombreUsuario() {
        return nombreUsuario;
    }

    public int getPuntaje() {
        return puntaje;
    }

    @ServerTimestamp // Es necesario para que Firebase se encargue de la asignacion del tiempo
    public Date getTimestamp() {
        return timestamp;
    }

    // Setters (opcionales)
    public void setNombreUsuario(String nombreUsuario) {
        this.nombreUsuario = nombreUsuario;
    }

    public void setPuntaje(int puntaje) {
        this.puntaje = puntaje;
    }

    public void setTimestamp(Date timestamp) {
        this.timestamp = timestamp;
    }
}
