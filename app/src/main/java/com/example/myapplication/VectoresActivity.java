package com.example.myapplication;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.*;

import java.util.*;

public class VectoresActivity extends AppCompatActivity {

    EditText etNumeros;
    TextView tvResultado;
    Button btnOrdenar, btnPromedio, btnMayorMenor, btnInvertir;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_vectores);

        etNumeros = findViewById(R.id.etNumeros);
        tvResultado = findViewById(R.id.tvResultadoVec);
        btnOrdenar = findViewById(R.id.btnOrdenar);
        btnPromedio = findViewById(R.id.btnPromedio);
        btnMayorMenor = findViewById(R.id.btnMayorMenor);
        btnInvertir = findViewById(R.id.btnInvertir);

        btnOrdenar.setOnClickListener(v -> {
            int[] vec = getVector();
            Arrays.sort(vec);
            tvResultado.setText("Ordenado: " + Arrays.toString(vec));
        });

        btnPromedio.setOnClickListener(v -> {
            int[] vec = getVector();
            double sum=0;
            for(int n:vec) sum+=n;
            tvResultado.setText("Promedio: " + (sum/vec.length));
        });

        btnMayorMenor.setOnClickListener(v -> {
            int[] vec = getVector();
            int max = Arrays.stream(vec).max().getAsInt();
            int min = Arrays.stream(vec).min().getAsInt();
            tvResultado.setText("Mayor: "+max+" | Menor: "+min);
        });

        btnInvertir.setOnClickListener(v -> {
            int[] vec = getVector();
            for(int i=0;i<vec.length/2;i++){
                int temp = vec[i];
                vec[i] = vec[vec.length-1-i];
                vec[vec.length-1-i] = temp;
            }
            tvResultado.setText("Invertido: " + Arrays.toString(vec));
        });
    }

    private int[] getVector(){
        String[] partes = etNumeros.getText().toString().split(",");
        int[] vec = new int[partes.length];
        for(int i=0;i<partes.length;i++){
            vec[i] = Integer.parseInt(partes[i].trim());
        }
        return vec;
    }
}
