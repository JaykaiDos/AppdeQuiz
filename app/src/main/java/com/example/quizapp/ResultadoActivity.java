package com.example.quizapp;

import android.content.Intent;
import android.graphics.Typeface;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class ResultadoActivity extends AppCompatActivity {

    private TextView textViewResultadoNombre;
    private TextView textViewResultadoPuntaje;
    private Button buttonVolverAlInicio;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_resultado);

        textViewResultadoNombre = findViewById(R.id.textViewResultadoNombre);
        textViewResultadoPuntaje = findViewById(R.id.textViewResultadoPuntaje);
        buttonVolverAlInicio = findViewById(R.id.buttonVolverAlInicio);

        // Utilizar fuentes personalizadas
        Typeface robotoMono = ResourcesCompat.getFont(this, R.font.roboto_mono);
        if (robotoMono != null) {
            textViewResultadoNombre.setTypeface(robotoMono);
            textViewResultadoPuntaje.setTypeface(robotoMono);
            buttonVolverAlInicio.setTypeface(robotoMono);
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main_resultado), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        String nombreUsuario = getIntent().getStringExtra("NOMBRE_USUARIO");
        int puntajeFinal = getIntent().getIntExtra("PUNTAJE_FINAL", 0);
        int totalPreguntas = getIntent().getIntExtra("TOTAL_PREGUNTAS", 0);

        textViewResultadoNombre.setText("¡Felicidades, " + nombreUsuario + "!");
        textViewResultadoPuntaje.setText("Tu puntuación: " + puntajeFinal + " / " + totalPreguntas);

        buttonVolverAlInicio.setOnClickListener(v -> {
            Intent intent = new Intent(ResultadoActivity.this, MainActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK); // Limpia la pila de actividades
            startActivity(intent);
            finish();
        });
    }
}
