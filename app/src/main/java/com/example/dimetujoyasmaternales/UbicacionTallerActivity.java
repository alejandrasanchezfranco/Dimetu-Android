package com.example.dimetujoyasmaternales;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class UbicacionTallerActivity extends AppCompatActivity {

    private static final String DIRECCION_TALLER = "Calle Utrera, 4, 11008 Cadiz, Spain";
    private static final String ETIQUETA_TALLER = "DIMETU Joyas Maternales - Calle Utrera 4, 1.o dcha, 11008 Cadiz";

    private TextView tvEstadoMapa;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ubicacion_taller);

        tvEstadoMapa = findViewById(R.id.tvEstadoMapa);
        Button btnAbrirGoogleMaps = findViewById(R.id.btnAbrirGoogleMaps);
        Button btnVolverUbicacion = findViewById(R.id.btnVolverUbicacion);

        btnAbrirGoogleMaps.setOnClickListener(v -> abrirEnGoogleMaps());
        btnVolverUbicacion.setOnClickListener(v -> finish());
    }

    private void abrirEnGoogleMaps() {
        Uri geoUri = Uri.parse("geo:0,0?q=" + Uri.encode(DIRECCION_TALLER + " (" + ETIQUETA_TALLER + ")"));
        Intent mapIntent = new Intent(Intent.ACTION_VIEW, geoUri);
        mapIntent.setPackage("com.google.android.apps.maps");

        try {
            startActivity(mapIntent);
            tvEstadoMapa.setVisibility(View.GONE);
        } catch (ActivityNotFoundException e) {
            Intent navegadorIntent = new Intent(
                    Intent.ACTION_VIEW,
                    Uri.parse("https://www.google.com/maps/search/?api=1&query=" + Uri.encode(DIRECCION_TALLER))
            );
            startActivity(navegadorIntent);
        }
    }
}