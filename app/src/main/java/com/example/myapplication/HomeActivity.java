package com.example.myapplication;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

public class HomeActivity extends AppCompatActivity {

    EditText etCantidad;
    Spinner spConversion;
    Button btnConvertir, btnLimpiar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        etCantidad = findViewById(R.id.etCantidad);
        spConversion = findViewById(R.id.spConversion);
        btnConvertir = findViewById(R.id.btnConvertir);
        btnLimpiar = findViewById(R.id.btnLimpiar);

        String[] opciones = {"Dólar a Euro", "Dólar a Peso", "Peso a Dólar", "Euro a Yen"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item, opciones);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spConversion.setAdapter(adapter);

        btnConvertir.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String valorStr = etCantidad.getText().toString().trim();

                if (valorStr.isEmpty()) {
                    Toast.makeText(HomeActivity.this, "Ingrese un valor válido", Toast.LENGTH_SHORT).show();
                    return;
                }

                double valor;
                try {
                    valor = Double.parseDouble(valorStr);
                } catch (NumberFormatException e) {
                    Toast.makeText(HomeActivity.this, "Debe ingresar un número", Toast.LENGTH_SHORT).show();
                    return;
                }

                String opcion = spConversion.getSelectedItem().toString();
                double resultado = 0;
                String monedaDestino = "";

                switch (opcion) {
                    case "Dólar a Euro":
                        resultado = valor * 0.92;
                        monedaDestino = "EUR";
                        break;
                    case "Dólar a Peso":
                        resultado = valor * 4100;
                        monedaDestino = "COP";
                        break;
                    case "Peso a Dólar":
                        resultado = valor / 4100;
                        monedaDestino = "USD";
                        break;
                    case "Euro a Yen":
                        resultado = valor * 160.5;
                        monedaDestino = "JPY";
                        break;
                }

                Toast.makeText(HomeActivity.this,
                        "Resultado: " + resultado + " " + monedaDestino,
                        Toast.LENGTH_LONG).show();
            }
        });

        btnLimpiar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                etCantidad.setText("");
                spConversion.setSelection(0);
                Toast.makeText(HomeActivity.this, "Formulario reiniciado", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
