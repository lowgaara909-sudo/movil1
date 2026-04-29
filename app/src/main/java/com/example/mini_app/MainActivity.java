package com.example.mini_app;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    EditText etN;
    Button btnGenerar;
    TextView tvResultado;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        // Ajuste de pantalla (lo tuyo)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // 🔹 Referencias UI
        etN = findViewById(R.id.etN);
        btnGenerar = findViewById(R.id.btnGenerar);
        tvResultado = findViewById(R.id.tvResultado);

        // 🔹 Evento botón
        btnGenerar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String input = etN.getText().toString();

                // ✅ VALIDACIONES
                if (input.isEmpty()) {
                    etN.setError("Campo obligatorio");
                    return;
                }

                int n;
                try {
                    n = Integer.parseInt(input);
                } catch (Exception e) {
                    etN.setError("Ingrese un número válido");
                    return;
                }

                if (n <= 0) {
                    etN.setError("n debe ser mayor que 0");
                    return;
                }

                // ✅ LÓGICA DE LA SERIE
                double valor = 1;
                double incremento = 1.5;
                double suma = 0;

                StringBuilder serie = new StringBuilder();

                for (int i = 0; i < n; i++) {

                    double termino = (i % 2 == 0) ? valor : -valor;

                    serie.append(termino);
                    if (i < n - 1) serie.append(", ");

                    suma += termino;

                    valor += incremento;
                    incremento += 1;
                }

                serie.append("\n\nSuma: ").append(suma);

                tvResultado.setText(serie.toString());
            }
        });
    }
}