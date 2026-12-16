package com.example.dimetujoyasmaternales;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.TextView;


import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager2.widget.ViewPager2;

import java.util.Arrays;
import java.util.List;

public class DetalleJoyaActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detalle_joya);

        TextView tvTituloDetalleJoya = findViewById(R.id.tvTituloDetalleJoya);
        TextView tvSubtituloDetalleJoya = findViewById(R.id.tvSubtituloDetalleJoya);
        ViewPager2 vpCarruselJoya = findViewById(R.id.vpCarruselJoya);
        Spinner spinnerRecuerdoJoya = findViewById(R.id.spinnerRecuerdoJoya);
        EditText etGrabadoJoya = findViewById(R.id.etGrabadoJoya);
        Button btnGuardarSeleccionJoya = findViewById(R.id.btnGuardarSeleccionJoya);
        Button btnVolverDetalle = findViewById(R.id.btnVolverDetalle);
        RadioGroup rgEnvioDetalle = findViewById(R.id.rgEnvioDetalle);

        btnVolverDetalle.setOnClickListener(v -> finish());

        // 1. Recibir datos enviados por Intent desde CatalogoActivity
        String nombreJoya = getIntent().getStringExtra("NOMBRE_JOYA");
        String infoJoya = getIntent().getStringExtra("INFO_JOYA");

        if (nombreJoya != null && !nombreJoya.isEmpty()) {
            tvTituloDetalleJoya.setText(nombreJoya);
        }
        if (infoJoya != null && !infoJoya.isEmpty()) {
            tvSubtituloDetalleJoya.setText(infoJoya);
        }

        // 2. Configurar el carrusel de fotos (ViewPager2 + SliderAdapter)
        List<Integer> fotosCarrusel = obtenerFotosParaJoya(nombreJoya);
        SliderAdapter sliderAdapter = new SliderAdapter(fotosCarrusel);
        vpCarruselJoya.setAdapter(sliderAdapter);

        // 3. Configurar el Spinner de recuerdos
        String[] tiposRecuerdo = {
                "Leche materna",
                "Cenizas",
                "Cabello",
                "Diente de leche"
        };
        ArrayAdapter<String> adapterRecuerdo = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                tiposRecuerdo
        );
        adapterRecuerdo.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerRecuerdoJoya.setAdapter(adapterRecuerdo);

        // 4. Guardar selección y envío, e ir directo a PagoActivity
        btnGuardarSeleccionJoya.setOnClickListener(v -> {
            String joyaActual = tvTituloDetalleJoya.getText().toString();
            String muestraElegida = spinnerRecuerdoJoya.getSelectedItem().toString();
            String grabado = etGrabadoJoya.getText().toString().trim();

            int idEnvio = rgEnvioDetalle.getCheckedRadioButtonId();
            String metodoEnvio = "Envío estándar";
            if (idEnvio != -1) {
                RadioButton rbEnvio = findViewById(idEnvio);
                metodoEnvio = rbEnvio.getText().toString();
            }

            Intent intent = new Intent(DetalleJoyaActivity.this, PagoActivity.class);
            intent.putExtra("NOMBRE_JOYA", joyaActual);
            intent.putExtra("TIPO_MUESTRA", muestraElegida);
            intent.putExtra("GRABADO", grabado);
            intent.putExtra("METODO_ENVIO", metodoEnvio);
            startActivity(intent);
        });
    }

    private List<Integer> obtenerFotosParaJoya(String nombreJoya) {
        if (nombreJoya == null) {
            return Arrays.asList(
                    R.drawable.colgante_corazon3,
                    R.drawable.colgante_luna,
                    R.drawable.alianza2
            );
        }

        switch (nombreJoya) {
            case "Colgante Corazón":
                return Arrays.asList(
                        R.drawable.colgante_corazon3,
                        R.drawable.colgante_corazon1,
                        R.drawable.colgante_corazon2
                );
            case "Colgante bala":
                return Arrays.asList(
                        R.drawable.colgante_bala_leche,
                        R.drawable.colgante_bala2,
                        R.drawable.colgante_bala3
                );
            case "Alianza":
                return Arrays.asList(
                        R.drawable.alianza2,
                        R.drawable.alianza1,
                        R.drawable.alianza3
                );
            case "Charm":
                return Arrays.asList(
                        R.drawable.charm2,
                        R.drawable.charm_leche,
                        R.drawable.charm3
                );
            case "Colgante Luna":
                return Arrays.asList(
                        R.drawable.colgante_luna,
                        R.drawable.colgante_luna2,
                        R.drawable.colgante_luna3
                );
            case "Colgante Inicial":
                return Arrays.asList(
                        R.drawable.colgante_inicial,
                        R.drawable.colgante_inicial2,
                        R.drawable.colgante_inicial3
                );
            case "Colgante Nombre":
                return Arrays.asList(
                        R.drawable.colgante_nombre,
                        R.drawable.colgante_nombre2,
                        R.drawable.colgante_nombre3
                );
            default:
                return Arrays.asList(
                        R.drawable.colgante_corazon3,
                        R.drawable.colgante_luna,
                        R.drawable.alianza2
                );
        }
    }
}