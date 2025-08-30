package com.example.calculadora;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class ViagemActivity extends AppCompatActivity implements View.OnClickListener {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_viagem);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Button btCalculaCusto = findViewById(R.id.btCalculaCusto);
        btCalculaCusto.setOnClickListener(this);

        Button btVoltarCombustivel = findViewById(R.id.btVoltarCombustivel);
        btVoltarCombustivel.setOnClickListener(this);

    }

    @Override
    public void onClick(View v) {
        if (v.getId() == R.id.btCalculaCusto) {
            calcular();
        } else if (v.getId() == R.id.btVoltarCombustivel) {
            finish();
        }
    }

    private void calcular() {
        EditText etDistancia = findViewById(R.id.etDistancia);
        EditText etValorLitro = findViewById(R.id.etValorLitro);
        EditText etMediaCarro = findViewById(R.id.etMediaCarro);

        int distancia = Integer.parseInt(etDistancia.getText().toString());
        int valorLitro = Integer.parseInt(etValorLitro.getText().toString());
        int mediaCarro = Integer.parseInt(etMediaCarro.getText().toString());

        int resultado = distancia * valorLitro / mediaCarro;

        Toast.makeText(
                ViagemActivity.this,
                "Vai gastar em média R$" + resultado,
                Toast.LENGTH_LONG
        ).show();

    }
}