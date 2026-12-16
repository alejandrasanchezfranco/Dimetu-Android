package com.example.dimetujoyasmaternales;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Locale;

public class PagoActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pago);

        SharedPreferences prefsIniciales = getSharedPreferences(LoginActivity.PREFS_SESION, MODE_PRIVATE);
        String emailInicial = prefsIniciales.getString(LoginActivity.CLAVE_EMAIL_ACTIVO, null);
        if (emailInicial == null || emailInicial.isEmpty()) {
            Intent intentLogin = new Intent(PagoActivity.this, LoginActivity.class);
            startActivity(intentLogin);
            finish();
            return;
        }

        TextView tvPagoJoya = findViewById(R.id.tvPagoJoya);
        TextView tvPagoMuestra = findViewById(R.id.tvPagoMuestra);
        TextView tvPagoGrabado = findViewById(R.id.tvPagoGrabado);
        TextView tvPagoEnvio = findViewById(R.id.tvPagoEnvio);
        TextView tvPagoTotal = findViewById(R.id.tvPagoTotal);
        TextView tvEstadoPago = findViewById(R.id.tvEstadoPago);
        RadioGroup rgMetodoPago = findViewById(R.id.rgMetodoPago);
        Button btnConfirmarPago = findViewById(R.id.btnConfirmarPago);
        Button btnVolverPago = findViewById(R.id.btnVolverPago);
        Button btnVolverInicioPago = findViewById(R.id.btnVolverInicioPago);

        String nombreJoya = getIntent().getStringExtra("nombre_joya");
        String tipoMuestra = getIntent().getStringExtra("tipo_muestra");
        String grabado = getIntent().getStringExtra("grabado");
        String metodoEnvio = getIntent().getStringExtra("metodo_envio");

        if (nombreJoya == null || nombreJoya.isEmpty()) {
            nombreJoya = "Joya personalizada";
        }
        if (tipoMuestra == null || tipoMuestra.isEmpty()) {
            tipoMuestra = "Muestra materna";
        }
        if (grabado == null || grabado.isEmpty()) {
            grabado = "Sin grabado";
        }
        if (metodoEnvio == null || metodoEnvio.isEmpty()) {
            metodoEnvio = "Envío estándar";
        }

        double precioBase = calcularPrecioJoya(nombreJoya);
        double costeEnvio = metodoEnvio.toLowerCase(Locale.ROOT).contains("urgente")
                ? 4.95
                : 0.0;
        double total = precioBase + costeEnvio;

        String totalFormateado = String.format(Locale.getDefault(), "%.2f €", total);

        tvPagoJoya.setText("Joya: " + nombreJoya);
        tvPagoMuestra.setText("Tipo de muestra: " + tipoMuestra);
        tvPagoGrabado.setText("Grabado / nota: " + grabado);
        tvPagoEnvio.setText("Forma de envío: " + metodoEnvio + (costeEnvio > 0 ? " (+4.95 €)" : " (Gratis)"));
        tvPagoTotal.setText("Total a pagar: " + totalFormateado);

        final String joyaFinal = nombreJoya;
        final String muestraFinal = tipoMuestra;
        final String grabadoFinal = grabado;
        final String envioFinal = metodoEnvio;

        btnConfirmarPago.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                SharedPreferences prefs = getSharedPreferences(LoginActivity.PREFS_SESION, MODE_PRIVATE);
                String emailActivo = prefs.getString(LoginActivity.CLAVE_EMAIL_ACTIVO, null);

                if (emailActivo == null || emailActivo.isEmpty()) {
                    tvEstadoPago.setText("Inicia sesión o crea tu cuenta para guardar tu pedido en tu perfil.");
                    Intent intentLogin = new Intent(PagoActivity.this, LoginActivity.class);
                    startActivity(intentLogin);
                    return;
                }

                int idPago = rgMetodoPago.getCheckedRadioButtonId();
                String metodoPagoTexto = "Tarjeta de crédito / débito";
                if (idPago != -1) {
                    RadioButton rbPago = findViewById(idPago);
                    metodoPagoTexto = rbPago.getText().toString();
                }

                PedidosDbHelper dbHelper = new PedidosDbHelper(PagoActivity.this);
                long idPedido = dbHelper.insertarPedido(
                        emailActivo,
                        joyaFinal,
                        muestraFinal,
                        grabadoFinal,
                        envioFinal,
                        metodoPagoTexto,
                        totalFormateado
                );

                tvEstadoPago.setText("¡Pedido #" + idPedido + " registrado en " + emailActivo + "! · Pago: " + metodoPagoTexto + " · Total: " + totalFormateado);
                btnConfirmarPago.setVisibility(View.GONE);
            }
        });

        btnVolverPago.setOnClickListener(v -> finish());

        btnVolverInicioPago.setOnClickListener(v -> {
            Intent intentInicio = new Intent(PagoActivity.this, MainActivity.class);
            intentInicio.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
            startActivity(intentInicio);
        });
        Button btnSeguirComprandoPago = findViewById(R.id.btnSeguirComprandoPago);
        btnSeguirComprandoPago.setOnClickListener(v -> {
            Intent intentCatalogo = new Intent(PagoActivity.this, CatalogoActivity.class);
            startActivity(intentCatalogo);
        });
    }

    private double calcularPrecioJoya(String nombreJoya) {
        switch (nombreJoya) {
            case "Colgante Inicial":
                return 55.00;
            case "Colgante Luna":
                return 59.00;
            case "Colgante Corazón":
                return 85.00;
            case "Colgante Nombre":
                return 65.00;
            case "Colgante Bala":
                return 75.00;
            case "Charm":
                return 85.00;
            case "Anillo":
                return 68.00;
            default:
                return 55.00;
        }
    }
}