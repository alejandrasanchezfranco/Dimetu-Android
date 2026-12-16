package com.example.dimetujoyasmaternales;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class CatalogoActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_catalogo);

        Button btnGestionEnvio = findViewById(R.id.btnGestionEnvio);
        btnGestionEnvio.setOnClickListener(v -> {
            Intent intent = new Intent(CatalogoActivity.this, GuiaMuestrasActivity.class);
            startActivity(intent);
        });

        Button btnVolverCatalogo = findViewById(R.id.btnVolverCatalogo);
        btnVolverCatalogo.setOnClickListener(v -> finish());

        configurarTarjeta(findViewById(R.id.cardColganteCorazon),
                "Colgante Corazón", "Encapsulado artesanal · 85,00 €");
        configurarTarjeta(findViewById(R.id.cardColganteBala),
                "Colgante bala", "Diseño minimalista · 75,00 €");
        configurarTarjeta(findViewById(R.id.cardAlianza),
                "Alianza", "Plata de Ley 925 · 210,00 €");
        configurarTarjeta(findViewById(R.id.cardCharm),
                "Charm", "Ojales en Plata de Ley 925 · 85,00 €");
        configurarTarjeta(findViewById(R.id.cardColganteLuna),
                "Colgante Luna", "Diseño elegante · 85,00 €");
        configurarTarjeta(findViewById(R.id.cardColganteInicial),
                "Colgante Inicial", "Totalmente personalizado · 85,00 €");
        configurarTarjeta(findViewById(R.id.cardColganteNombre),
                "Colgante Nombre", "Hecho a mano con nombre · 90,00 €");
    }
    private void configurarTarjeta(View tarjeta, String nombreJoya, String infoJoya) {
        if (tarjeta == null) return;
        tarjeta.setOnClickListener(v -> {
            Intent intent = new Intent(CatalogoActivity.this, DetalleJoyaActivity.class);
            intent.putExtra("NOMBRE_JOYA", nombreJoya);
            intent.putExtra("INFO_JOYA", infoJoya);
            startActivity(intent);
        });
    }
}