package com.example.dimetujoyasmaternales;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {

    public static final String PREFS_SESION = "sesion_dimetu";
    public static final String CLAVE_EMAIL_ACTIVO = "email_activo";
    public static final String CLAVE_NOMBRE_ACTIVO = "nombre_activo";

    private EditText etNombreLogin;
    private EditText etEmailLogin;
    private EditText etPassLogin;
    private TextView tvEstadoLogin;
    private PedidosDbHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        dbHelper = new PedidosDbHelper(this);

        etNombreLogin = findViewById(R.id.etNombreLogin);
        etEmailLogin = findViewById(R.id.etEmailLogin);
        etPassLogin = findViewById(R.id.etPassLogin);
        tvEstadoLogin = findViewById(R.id.tvEstadoLogin);

        Button btnIniciarSesion = findViewById(R.id.btnIniciarSesion);
        Button btnRegistrarCuenta = findViewById(R.id.btnRegistrarCuenta);
        Button btnVolverLogin = findViewById(R.id.btnVolverLogin);

        btnIniciarSesion.setOnClickListener(v -> intentarIniciarSesion());
        btnRegistrarCuenta.setOnClickListener(v -> intentarCrearCuenta());
        btnVolverLogin.setOnClickListener(v -> finish());
    }

    private void intentarIniciarSesion() {
        String email = etEmailLogin.getText().toString().trim().toLowerCase();
        String password = etPassLogin.getText().toString().trim();

        if (email.isEmpty() || password.isEmpty()) {
            tvEstadoLogin.setText("Introduce tu correo electrónico y contraseña.");
            return;
        }

        String nombreUsuario = dbHelper.validarUsuario(email, password);
        if (nombreUsuario != null) {
            guardarSesionActiva(email, nombreUsuario);
            finish();
        } else if (!dbHelper.existeUsuario(email)) {
            tvEstadoLogin.setText("Ese correo no está registrado todavía. Crea tu cuenta abajo.");
        } else {
            tvEstadoLogin.setText("Contraseña incorrecta. Revísala o crea tu cuenta abajo.");
        }
    }

    private void intentarCrearCuenta() {
        String nombre = etNombreLogin.getText().toString().trim();
        String email = etEmailLogin.getText().toString().trim().toLowerCase();
        String password = etPassLogin.getText().toString().trim();

        if (nombre.isEmpty()) {
            tvEstadoLogin.setText("Escribe tu nombre para crear la cuenta.");
            return;
        }
        if (email.isEmpty() || !email.contains("@")) {
            tvEstadoLogin.setText("Introduce un correo electrónico válido.");
            return;
        }
        if (password.length() < 4) {
            tvEstadoLogin.setText("La contraseña debe tener al menos 4 caracteres.");
            return;
        }

        if (dbHelper.existeUsuario(email)) {
            tvEstadoLogin.setText("Ya existe una cuenta con ese correo. Pulsa Iniciar sesión.");
            return;
        }

        boolean creada = dbHelper.registrarUsuario(nombre, email, password);
        if (creada) {
            guardarSesionActiva(email, nombre);
            finish();
        } else {
            tvEstadoLogin.setText("No se pudo crear la cuenta. Inténtalo de nuevo.");
        }
    }

    private void guardarSesionActiva(String email, String nombre) {
        SharedPreferences prefs = getSharedPreferences(PREFS_SESION, MODE_PRIVATE);
        prefs.edit()
                .putString(CLAVE_EMAIL_ACTIVO, email)
                .putString(CLAVE_NOMBRE_ACTIVO, nombre)
                .apply();
    }
}