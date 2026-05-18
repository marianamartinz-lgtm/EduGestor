package com.example.edugestor;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class DashboardActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Garante que o Java use o seu layout 'activity_dashboard'
        setContentView(R.layout.activity_dashboard);

        // Remove a barra de título do topo para o design ficar mais moderno
        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }

        // Recupera o nome enviado pela tela anterior
        String nomeRecebido = getIntent().getStringExtra("NOME_USER");
        TextView txtBoasVindas = findViewById(R.id.txtBoasVindas);

        if (nomeRecebido != null && !nomeRecebido.isEmpty()) {
            txtBoasVindas.setText("Olá, Prof. " + nomeRecebido + "!");
        }
    }
}