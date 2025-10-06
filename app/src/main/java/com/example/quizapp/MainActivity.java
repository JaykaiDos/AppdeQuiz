package com.example.quizapp;

import android.content.Intent;
import android.graphics.Typeface;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private EditText editTextNombre;
    private Button buttonIniciarQuiz;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        editTextNombre = findViewById(R.id.editTextNombre);
        buttonIniciarQuiz = findViewById(R.id.buttonIniciarQuiz);

        Typeface robotoMono = ResourcesCompat.getFont(this, R.font.roboto_mono);
        if (robotoMono != null) {
            editTextNombre.setTypeface(robotoMono);
            buttonIniciarQuiz.setTypeface(robotoMono);
        }


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> { // 'main' debe ser el ID del layout raíz en activity_main.xml
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        buttonIniciarQuiz.setOnClickListener(v -> {
            String nombre = editTextNombre.getText().toString().trim();
            if (nombre.isEmpty()) {
                editTextNombre.setError("Por favor, ingresa tu nombre");
                return;
            }

            Intent intent = new Intent(MainActivity.this, QuizActivity.class);
            intent.putExtra("NOMBRE_USUARIO", nombre);
            startActivity(intent);
        });
    }
}
