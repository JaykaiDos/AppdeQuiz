package com.example.quizapp;

import android.content.Intent;
import android.graphics.Typeface;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.firebase.firestore.FirebaseFirestore;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class QuizActivity extends AppCompatActivity {

    private TextView textViewPregunta;
    private RadioGroup radioGroupOpciones;
    private RadioButton radioButtonOpcion1, radioButtonOpcion2, radioButtonOpcion3, radioButtonOpcion4;
    private Button buttonSiguiente;
    private TextView textViewNumeroPregunta;

    private List<Pregunta> listaPreguntas;
    private int preguntaActualIndex = 0;
    private int puntaje = 0;
    private String nombreUsuario;

    private static final String TAG = "QuizActivity";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_quiz);

        // Obtener el nombre del usuario de la actividad anterior
        nombreUsuario = getIntent().getStringExtra("NOMBRE_USUARIO");
        if (nombreUsuario == null || nombreUsuario.isEmpty()) {
            nombreUsuario = "Jugador Anónimo"; // Valor por defecto
        }

        textViewPregunta = findViewById(R.id.textViewPregunta);
        radioGroupOpciones = findViewById(R.id.radioGroupOpciones);
        radioButtonOpcion1 = findViewById(R.id.radioButtonOpcion1);
        radioButtonOpcion2 = findViewById(R.id.radioButtonOpcion2);
        radioButtonOpcion3 = findViewById(R.id.radioButtonOpcion3);
        radioButtonOpcion4 = findViewById(R.id.radioButtonOpcion4);
        buttonSiguiente = findViewById(R.id.buttonSiguiente);
        textViewNumeroPregunta = findViewById(R.id.textViewNumeroPregunta);

        // Aplicar fuente personalizada
        Typeface robotoMono = ResourcesCompat.getFont(this, R.font.roboto_mono); // Asegúrate de tener roboto_mono.ttf en res/font
        textViewPregunta.setTypeface(robotoMono);
        radioButtonOpcion1.setTypeface(robotoMono);
        radioButtonOpcion2.setTypeface(robotoMono);
        radioButtonOpcion3.setTypeface(robotoMono);
        radioButtonOpcion4.setTypeface(robotoMono);
        buttonSiguiente.setTypeface(robotoMono);
        textViewNumeroPregunta.setTypeface(robotoMono);


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main_quiz), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        cargarPreguntas();
        mostrarSiguientePregunta();

        buttonSiguiente.setOnClickListener(v -> {
            if (radioGroupOpciones.getCheckedRadioButtonId() == -1) {
                Toast.makeText(QuizActivity.this, "Por favor, selecciona una opción", Toast.LENGTH_SHORT).show();
                return;
            }

            verificarRespuesta();
            preguntaActualIndex++;

            if (preguntaActualIndex < listaPreguntas.size()) {
                mostrarSiguientePregunta();
            } else {
                finalizarQuiz();
            }
        });
    }

    private void cargarPreguntas() {
        listaPreguntas = new ArrayList<>();

        listaPreguntas.add(new Pregunta("¿Cuál es el planeta más grande del sistema solar?",
                Arrays.asList("Tierra", "Júpiter", "Marte", "Saturno"), 1));
        listaPreguntas.add(new Pregunta("¿En qué año llegó el hombre a la luna?",
                Arrays.asList("1965", "1969", "1972", "1950"), 1));
        listaPreguntas.add(new Pregunta("¿Cuál es el río más largo del mundo?",
                Arrays.asList("Nilo", "Amazonas", "Misisipi", "Yangtsé"), 0));
        listaPreguntas.add(new Pregunta("¿Quién escribió 'Cien años de soledad'?",
                Arrays.asList("Mario Vargas Llosa", "Julio Cortázar", "Gabriel García Márquez", "Jorge Luis Borges"), 2));
        listaPreguntas.add(new Pregunta("¿Cuál es el símbolo químico del oro?",
                Arrays.asList("Ag", "Au", "Pb", "Fe"), 1));

        // Barajar preguntas para que aparezcan en orden aleatorio
        Collections.shuffle(listaPreguntas);
    }

    private void mostrarSiguientePregunta() {
        radioGroupOpciones.clearCheck();
        if (preguntaActualIndex < listaPreguntas.size()) {
            Pregunta preguntaActual = listaPreguntas.get(preguntaActualIndex);
            textViewPregunta.setText(preguntaActual.getTextoPregunta());
            List<String> opciones = preguntaActual.getOpciones();

            // Establece el texto de los RadioButtons
            if (opciones.size() >= 4) {
                radioButtonOpcion1.setText(opciones.get(0));
                radioButtonOpcion2.setText(opciones.get(1));
                radioButtonOpcion3.setText(opciones.get(2));
                radioButtonOpcion4.setText(opciones.get(3));
            } else {
                // Manejar el caso de menos de 4 opciones si es necesario
                Log.e(TAG, "La pregunta no tiene suficientes opciones: " + preguntaActual.getTextoPregunta());
            }

            textViewNumeroPregunta.setText("Pregunta: " + (preguntaActualIndex + 1) + "/" + listaPreguntas.size());

            if (preguntaActualIndex == listaPreguntas.size() - 1) {
                buttonSiguiente.setText("Finalizar Quiz");
            } else {
                buttonSiguiente.setText("Siguiente");
            }
        }
    }

    private void verificarRespuesta() {
        int radioButtonID = radioGroupOpciones.getCheckedRadioButtonId();
        View radioButton = radioGroupOpciones.findViewById(radioButtonID);
        int idx = radioGroupOpciones.indexOfChild(radioButton);

        Pregunta preguntaActual = listaPreguntas.get(preguntaActualIndex);
        if (idx == preguntaActual.getRespuestaCorrecta()) {
            puntaje++;
        }
    }

    private void finalizarQuiz() {
        guardarResultadoEnFirestore();

        Intent intent = new Intent(QuizActivity.this, ResultadoActivity.class); // Necesitarás crear ResultadoActivity
        intent.putExtra("NOMBRE_USUARIO", nombreUsuario);
        intent.putExtra("PUNTAJE_FINAL", puntaje);
        intent.putExtra("TOTAL_PREGUNTAS", listaPreguntas.size());
        startActivity(intent);
        finish(); // Finaliza QuizActivity para que no se pueda volver atrás
    }

    private void guardarResultadoEnFirestore() {
        FirebaseFirestore db = FirebaseFirestore.getInstance();
        Resultado resultado = new Resultado(nombreUsuario, puntaje);

        db.collection("ranking")
                .add(resultado)
                .addOnSuccessListener(documentReference ->
                        Log.d(TAG, "Resultado guardado con ID: " + documentReference.getId()))
                .addOnFailureListener(e ->
                        Log.w(TAG, "Error al guardar resultado", e));
    }
}
