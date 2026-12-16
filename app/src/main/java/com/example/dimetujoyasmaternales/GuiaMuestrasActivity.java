package com.example.dimetujoyasmaternales;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class GuiaMuestrasActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_guia_muestras);

        Button btnIrCatalogoDesdeGuia = findViewById(R.id.btnIrCatalogoDesdeGuia);
        Button btnVolverDesdeGuia = findViewById(R.id.btnVolverDesdeGuia);

        btnIrCatalogoDesdeGuia.setOnClickListener(v -> {
            Intent intent = new Intent(GuiaMuestrasActivity.this, CatalogoActivity.class);
            startActivity(intent);
        });

        btnVolverDesdeGuia.setOnClickListener(v -> finish());
    }
}