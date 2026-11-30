package com.example.ahorcado;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import java.util.Random;

public class MainActivity extends AppCompatActivity implements View.OnClickListener {


    TextView visitita, perdiste;
    ImageView imagenproyectada;
    EditText editadito;
    Button botoncito;

    String[] cadenitas = {"KIKI", "KIKIN", "KIKITO", "KIKOTE", "GATOTE", "PAPOI"};
    String palabraSecreta;
    StringBuilder palabraGuiones;
    int errores;
    final int MAX_ERRORES = 6;

    int[] imagenesAhorcado = {
            R.drawable.ahorcado0,
            R.drawable.ahorcado1,
            R.drawable.ahorcado2,
            R.drawable.ahorcado3,
            R.drawable.ahorcado4,
            R.drawable.ahorcado5,
            R.drawable.ahorcado6
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);


        setContentView(R.layout.activity_main);

        visitita = findViewById(R.id.palabrin);
        perdiste = findViewById(R.id.perdiste);
        imagenproyectada = findViewById(R.id.imagenproyectada);
        editadito = findViewById(R.id.palabritaemergente);
        botoncito = findViewById(R.id.adivina);


        botoncito.setOnClickListener(this);

        iniciarJuego();
        actualizarInterfaz();
    }

    @Override
    public void onClick(View v) {
        if (v.getId() == R.id.adivina) {
            procesarIntento();
        }
    }

    public void iniciarJuego() {
        errores = 0;
        Random random = new Random();
        int sorteadito = random.nextInt(cadenitas.length);
        palabraSecreta = cadenitas[sorteadito];

        palabraGuiones = new StringBuilder();
        for (int i = 0; i < palabraSecreta.length(); i++) {
            palabraGuiones.append("_ ");
        }
    }

    private void procesarIntento() {
        String textoInput = editadito.getText().toString().toUpperCase();
        editadito.setText("");

        if (textoInput.isEmpty()) {
            Toast.makeText(this, "Ingresa una letrita ", Toast.LENGTH_SHORT).show();
            return;
        }

        char letra = textoInput.charAt(0);
        boolean acierto = false;

        for (int i = 0; i < palabraSecreta.length(); i++) {
            if (palabraSecreta.charAt(i) == letra) {
                palabraGuiones.setCharAt(i * 2, letra);
                acierto = true;
            }
        }

        if (!acierto) {
            errores++;
        }
        actualizarInterfaz();

        if (!palabraGuiones.toString().contains("_")) {
            Toast.makeText(this, "OH CIELOS, ganaste.", Toast.LENGTH_LONG).show();
            iniciarJuego();
            actualizarInterfaz();
        } else if (errores >= MAX_ERRORES) {
            Toast.makeText(this, "iiiiii perdisteee, la palabra era: " + palabraSecreta, Toast.LENGTH_LONG).show();
            iniciarJuego();
            actualizarInterfaz();

        }
    }

    private void actualizarInterfaz() {
        visitita.setText(palabraGuiones.toString());

        if (errores < imagenesAhorcado.length) {
            imagenproyectada.setImageResource(imagenesAhorcado[errores]);
        }
    }
}