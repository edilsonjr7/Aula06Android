package com.example.aula06;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private Handler handler;
    private Runnable runnable;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        EditText nomeHospede = findViewById(R.id.editTextNome);
        EditText qtHospede = findViewById(R.id.editTextNumber);
        EditText qtDiarias = findViewById(R.id.editText3);

        Button calcularReserva = findViewById(R.id.button);
        TextView resultado = findViewById(R.id.textView);

        handler = new Handler(Looper.getMainLooper());

        calcularReserva.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int valorDiaria = 180;
                String qtdHospedesStr = qtHospede.getText().toString();
                String qtdDiariasStr = qtDiarias.getText().toString();
                String nomeHospedeStr = nomeHospede.getText().toString();

                resultado.setText("Aguarde, redirecionando em 5 segundos...");

                // Cancela qualquer delay anterior (evita duplicar cliques)
                if (runnable != null) handler.removeCallbacks(runnable);

                runnable = () -> {
                    Intent intent = new Intent(MainActivity.this, SegundaTela.class);
                    intent.putExtra("ValorDaDiaria", valorDiaria);
                    intent.putExtra("QuantidadeDeHospedes", qtdHospedesStr);
                    intent.putExtra("QuantidadeDeDiarias ", qtdDiariasStr);
                    intent.putExtra("QuantidadeDeNomes ", nomeHospedeStr);
                    startActivity(intent);
                };

                handler.postDelayed(runnable, 5000); // ⏱ 5 segundos
            }
        });
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (handler != null && runnable != null) {
            handler.removeCallbacks(runnable); // evita crash se fechar antes dos 5s
        }
    }
}