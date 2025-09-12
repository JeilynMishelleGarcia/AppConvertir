package com.example.myapplication;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

public class GeometryActivity extends AppCompatActivity {

    EditText x1, y1, x2, y2;
    TextView resultado;
    Button btnPendiente, btnPuntoMedio, btnCuadrantes, btnDistanciaOrigen;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_geometry);

        x1 = findViewById(R.id.etX1);
        y1 = findViewById(R.id.etY1);
        x2 = findViewById(R.id.etX2);
        y2 = findViewById(R.id.etY2);
        resultado = findViewById(R.id.tvResultado);

        btnPendiente = findViewById(R.id.btnPendiente);
        btnPuntoMedio = findViewById(R.id.btnPuntoMedio);
        btnCuadrantes = findViewById(R.id.btnCuadrantes);
        btnDistanciaOrigen = findViewById(R.id.btnDistanciaOrigen);

        btnPendiente.setOnClickListener(v -> {
            double dx = Double.parseDouble(x2.getText().toString()) - Double.parseDouble(x1.getText().toString());
            double dy = Double.parseDouble(y2.getText().toString()) - Double.parseDouble(y1.getText().toString());
            resultado.setText("Pendiente: " + (dy/dx));
        });

        btnPuntoMedio.setOnClickListener(v -> {
            double xm = (Double.parseDouble(x1.getText().toString()) + Double.parseDouble(x2.getText().toString())) / 2;
            double ym = (Double.parseDouble(y1.getText().toString()) + Double.parseDouble(y2.getText().toString())) / 2;
            resultado.setText("Punto medio: ("+xm+", "+ym+")");
        });

        btnCuadrantes.setOnClickListener(v -> {
            String c1 = obtenerCuadrante(Double.parseDouble(x1.getText().toString()), Double.parseDouble(y1.getText().toString()));
            String c2 = obtenerCuadrante(Double.parseDouble(x2.getText().toString()), Double.parseDouble(y2.getText().toString()));
            resultado.setText("P1 en " + c1 + "\nP2 en " + c2);
        });

        btnDistanciaOrigen.setOnClickListener(v -> {
            double d1 = Math.sqrt(Math.pow(Double.parseDouble(x1.getText().toString()),2)+Math.pow(Double.parseDouble(y1.getText().toString()),2));
            double d2 = Math.sqrt(Math.pow(Double.parseDouble(x2.getText().toString()),2)+Math.pow(Double.parseDouble(y2.getText().toString()),2));
            resultado.setText("Distancia P1 al origen: " + d1 + "\nDistancia P2 al origen: " + d2);
        });
    }

    private String obtenerCuadrante(double x, double y){
        if(x>0 && y>0) return "1er cuadrante";
        else if(x<0 && y>0) return "2do cuadrante";
        else if(x<0 && y<0) return "3er cuadrante";
        else if(x>0 && y<0) return "4to cuadrante";
        else return "Eje";
    }
}