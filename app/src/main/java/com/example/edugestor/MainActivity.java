package com.example.edugestor;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }

        // Se o seu XML usar outro ID (como R.id.nome), mude o ID aqui dentro do findById!
        final EditText editNome = findViewById(R.id.editNome);
        Button btnCriarConta = findViewById(R.id.btnCriarConta);

        btnCriarConta.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String nomeUsuario = editNome.getText().toString();

                // Intent que abre a DashboardActivity enviando o nome digitado
                Intent intent = new Intent(MainActivity.this, DashboardActivity.class);
                intent.putExtra("NOME_USER", nomeUsuario);
                startActivity(intent);
            }
        });
    }
}