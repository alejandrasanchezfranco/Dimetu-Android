package com.example.dimetujoyasmaternales;

import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.List;

public class MisPedidosActivity extends AppCompatActivity {

    private LinearLayout contenedorListaPedidos;
    private TextView tvUsuarioMisPedidos;
    private Button btnIrLoginMisPedidos;
    private Button btnCrearCuentaMisPedidos;
    private Button btnSeguirComprandoMisPedidos;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_mis_pedidos);

        contenedorListaPedidos = findViewById(R.id.contenedorListaPedidos);
        tvUsuarioMisPedidos = findViewById(R.id.tvUsuarioMisPedidos);
        btnIrLoginMisPedidos = findViewById(R.id.btnIrLoginMisPedidos);
        btnCrearCuentaMisPedidos = findViewById(R.id.btnCrearCuentaMisPedidos);
        btnSeguirComprandoMisPedidos = findViewById(R.id.btnSeguirComprandoMisPedidos);
        Button btnVolverMisPedidos = findViewById(R.id.btnVolverMisPedidos);

        View.OnClickListener abrirLogin = v -> {
            Intent intent = new Intent(MisPedidosActivity.this, LoginActivity.class);
            startActivity(intent);
        };

        btnIrLoginMisPedidos.setOnClickListener(abrirLogin);
        btnCrearCuentaMisPedidos.setOnClickListener(abrirLogin);

        btnSeguirComprandoMisPedidos.setOnClickListener(v -> {
            Intent intent = new Intent(MisPedidosActivity.this, CatalogoActivity.class);
            startActivity(intent);
        });

        btnVolverMisPedidos.setOnClickListener(v -> finish());
    }

    @Override
    protected void onResume() {
        super.onResume();
        cargarPedidosUsuarioActivo();
    }

    private void cargarPedidosUsuarioActivo() {
        contenedorListaPedidos.removeAllViews();

        SharedPreferences prefs = getSharedPreferences(LoginActivity.PREFS_SESION, MODE_PRIVATE);
        String emailActivo = prefs.getString(LoginActivity.CLAVE_EMAIL_ACTIVO, null);
        String nombreActivo = prefs.getString(LoginActivity.CLAVE_NOMBRE_ACTIVO, null);

        if (emailActivo == null || emailActivo.isEmpty()) {
            tvUsuarioMisPedidos.setVisibility(View.GONE);
            btnIrLoginMisPedidos.setVisibility(View.VISIBLE);
            btnCrearCuentaMisPedidos.setVisibility(View.VISIBLE);
            btnSeguirComprandoMisPedidos.setVisibility(View.GONE);

            TextView tvAviso = new TextView(this);
            tvAviso.setText("Inicia sesión o crea tu cuenta para consultar el historial de tus piezas.");
            tvAviso.setTextColor(Color.parseColor("#6E6663"));
            tvAviso.setTextSize(15f);
            tvAviso.setGravity(Gravity.CENTER);
            tvAviso.setLineSpacing(6f, 1.0f);
            tvAviso.setPadding(12, 16, 12, 16);
            contenedorListaPedidos.addView(tvAviso);
            return;
        }

        tvUsuarioMisPedidos.setVisibility(View.VISIBLE);
        btnIrLoginMisPedidos.setVisibility(View.GONE);
        btnCrearCuentaMisPedidos.setVisibility(View.GONE);
        btnSeguirComprandoMisPedidos.setVisibility(View.VISIBLE);

        String etiquetaUsuario = (nombreActivo != null && !nombreActivo.isEmpty())
                ? nombreActivo + " (" + emailActivo + ")"
                : emailActivo;
        tvUsuarioMisPedidos.setText("Cuenta activa: " + etiquetaUsuario);

        PedidosDbHelper dbHelper = new PedidosDbHelper(this);
        List<String> pedidos = dbHelper.obtenerPedidosPorUsuario(emailActivo);

        if (pedidos.isEmpty()) {
            TextView tvVacio = new TextView(this);
            tvVacio.setText("Este perfil todavía no tiene pedidos registrados.");
            tvVacio.setTextColor(Color.parseColor("#6E6663"));
            tvVacio.setTextSize(15f);
            tvVacio.setGravity(Gravity.CENTER);
            tvVacio.setPadding(12, 16, 12, 16);
            contenedorListaPedidos.addView(tvVacio);
        } else {
            for (String pedidoTexto : pedidos) {
                LinearLayout tarjetaPedido = new LinearLayout(this);
                tarjetaPedido.setOrientation(LinearLayout.VERTICAL);
                tarjetaPedido.setBackgroundColor(Color.parseColor("#E6C2C6"));
                tarjetaPedido.setPadding(36, 32, 36, 32);

                LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.MATCH_PARENT,
                        LinearLayout.LayoutParams.WRAP_CONTENT
                );
                params.setMargins(0, 0, 0, 28);
                tarjetaPedido.setLayoutParams(params);

                TextView tvPedido = new TextView(this);
                tvPedido.setText(pedidoTexto);
                tvPedido.setTextColor(Color.parseColor("#3D3938"));
                tvPedido.setTextSize(14f);
                tvPedido.setLineSpacing(6f, 1.0f);

                tarjetaPedido.addView(tvPedido);
                contenedorListaPedidos.addView(tarjetaPedido);
            }
        }
    }
}