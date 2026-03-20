package com.example.aula06;

import android.os.Bundle;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class SegundaTela extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_segunda_tela);
        TextView resultado = findViewById(R.id.textView2);
        int valorDiaria = getIntent().getIntExtra("ValorDaDiaria", 0);
        String nomeHospede = getIntent().getStringExtra("QuantidadeDeNomes");
        String qtdDiarias = getIntent().getStringExtra("QuantidadeDeDiarias");
        String qtdHospedes = getIntent().getStringExtra("QuantidadeDeHospedes");
        int qtdDiariaInt = Integer.parseInt(qtdDiarias);
        int qtdHospedesInt = Integer.parseInt(qtdHospedes);


        double valorEstadia = valorDiaria * qtdDiariaInt * qtdHospedesInt;

       resultado.setText("Prezado senhor(a) " + nomeHospede + "\nSua estadia total custa R$: " + valorEstadia );

    }
}