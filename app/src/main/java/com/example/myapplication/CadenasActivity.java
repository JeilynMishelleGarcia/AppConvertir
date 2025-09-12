package com.example.myapplication;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.*;

public class CadenasActivity extends AppCompatActivity {

    EditText etCadena;
    TextView tvResultado;
    Button btnMayusMinus, btnContar, btnEliminarVocales, btnPalabras;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cadenas);

        etCadena = findViewById(R.id.etCadena);
        tvResultado = findViewById(R.id.tvResultadoCad);
        btnMayusMinus = findViewById(R.id.btnMayusMinus);
        btnContar = findViewById(R.id.btnContar);
        btnEliminarVocales = findViewById(R.id.btnEliminarVocales);
        btnPalabras = findViewById(R.id.btnPalabras);

        btnMayusMinus.setOnClickListener(v -> {
            String txt = etCadena.getText().toString();
            if(txt.equals(txt.toUpperCase())){
                tvResultado.setText(txt.toLowerCase());
            } else {
                tvResultado.setText(txt.toUpperCase());
            }
        });

        btnContar.setOnClickListener(v -> {
            String txt = etCadena.getText().toString().toLowerCase();
            int vocales=0, consonantes=0;
            for(char c: txt.toCharArray()){
                if("aeiou".indexOf(c)>=0) vocales++;
                else if(Character.isLetter(c)) consonantes++;
            }
            tvResultado.setText("Vocales: "+vocales+" | Consonantes: "+consonantes);
        });

        btnEliminarVocales.setOnClickListener(v -> {
            String txt = etCadena.getText().toString().replaceAll("[aeiouAEIOU]", "");
            tvResultado.setText(txt);
        });

        btnPalabras.setOnClickListener(v -> {
            String txt = etCadena.getText().toString().trim();
            int count = txt.isEmpty()?0:txt.split("\\s+").length;
            tvResultado.setText("Número de palabras: " + count);
        });
    }
}
