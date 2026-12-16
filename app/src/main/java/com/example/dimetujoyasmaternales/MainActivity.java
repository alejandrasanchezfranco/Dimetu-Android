package com.example.dimetujoyasmaternales;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.content.SharedPreferences;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        SharedPreferences prefs = getSharedPreferences(LoginActivity.PREFS_SESION, MODE_PRIVATE);
        prefs.edit().clear().apply();

        Button btnUbicacionTaller = findViewById(R.id.btnUbicacionTaller);
        btnUbicacionTaller.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, UbicacionTallerActivity.class);
            startActivity(intent);
        });

        Button btnVerCatalogo = findViewById(R.id.btnVerCatalogo);
        btnVerCatalogo.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, CatalogoActivity.class);
            startActivity(intent);
        });

        Button btnGuiaEnvio = findViewById(R.id.btnGuiaEnvio);
        btnGuiaEnvio.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, GuiaMuestrasActivity.class);
            startActivity(intent);
        });
        Button btnMisPedidos = findViewById(R.id.btnMisPedidos);
        btnMisPedidos.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, MisPedidosActivity.class);
            startActivity(intent);
        });
    }

}