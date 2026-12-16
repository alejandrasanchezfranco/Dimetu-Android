package com.example.dimetujoyasmaternales;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;
import java.util.List;

public class PedidosDbHelper extends SQLiteOpenHelper {

    private static final String NOMBRE_BD = "dimetu_joyas.db";
    private static final int VERSION_BD = 2;

    public static final String TABLA_USUARIOS = "usuarios";
    public static final String COL_USR_ID = "id";
    public static final String COL_USR_NOMBRE = "nombre";
    public static final String COL_USR_EMAIL = "email";
    public static final String COL_USR_PASSWORD = "password";

    public static final String TABLA_PEDIDOS = "pedidos";
    public static final String COL_ID = "id";
    public static final String COL_USUARIO_EMAIL = "usuario_email";
    public static final String COL_JOYA = "joya";
    public static final String COL_MUESTRA = "muestra";
    public static final String COL_GRABADO = "grabado";
    public static final String COL_ENVIO = "envio";
    public static final String COL_METODO_PAGO = "metodo_pago";
    public static final String COL_TOTAL = "total";

    public PedidosDbHelper(Context context) {
        super(context, NOMBRE_BD, null, VERSION_BD);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String crearUsuarios = "CREATE TABLE " + TABLA_USUARIOS + " ("
                + COL_USR_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                + COL_USR_NOMBRE + " TEXT NOT NULL, "
                + COL_USR_EMAIL + " TEXT NOT NULL UNIQUE, "
                + COL_USR_PASSWORD + " TEXT NOT NULL)";
        db.execSQL(crearUsuarios);

        String crearPedidos = "CREATE TABLE " + TABLA_PEDIDOS + " ("
                + COL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                + COL_USUARIO_EMAIL + " TEXT NOT NULL, "
                + COL_JOYA + " TEXT NOT NULL, "
                + COL_MUESTRA + " TEXT NOT NULL, "
                + COL_GRABADO + " TEXT NOT NULL, "
                + COL_ENVIO + " TEXT NOT NULL, "
                + COL_METODO_PAGO + " TEXT NOT NULL, "
                + COL_TOTAL + " TEXT NOT NULL)";
        db.execSQL(crearPedidos);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLA_PEDIDOS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLA_USUARIOS);
        onCreate(db);
    }

    public boolean existeUsuario(String email) {
        if (email == null) return false;
        String emailLimpio = email.trim().toLowerCase();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(
                TABLA_USUARIOS,
                new String[]{COL_USR_ID},
                "LOWER(" + COL_USR_EMAIL + ") = ?",
                new String[]{emailLimpio},
                null,
                null,
                null
        );
        boolean existe = cursor.moveToFirst();
        cursor.close();
        return existe;
    }

    public boolean registrarUsuario(String nombre, String email, String password) {
        if (nombre == null || email == null || password == null) return false;
        String nombreLimpio = nombre.trim();
        String emailLimpio = email.trim().toLowerCase();
        String passLimpia = password.trim();

        if (existeUsuario(emailLimpio)) {
            return false;
        }

        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COL_USR_NOMBRE, nombreLimpio);
        values.put(COL_USR_EMAIL, emailLimpio);
        values.put(COL_USR_PASSWORD, passLimpia);

        long resultado = db.insert(TABLA_USUARIOS, null, values);
        return resultado != -1;
    }

    public String validarUsuario(String email, String password) {
        if (email == null || password == null) return null;
        String emailLimpio = email.trim().toLowerCase();
        String passLimpia = password.trim();

        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(
                TABLA_USUARIOS,
                new String[]{COL_USR_NOMBRE},
                "LOWER(" + COL_USR_EMAIL + ") = ? AND " + COL_USR_PASSWORD + " = ?",
                new String[]{emailLimpio, passLimpia},
                null,
                null,
                null
        );

        String nombreEncontrado = null;
        if (cursor.moveToFirst()) {
            nombreEncontrado = cursor.getString(0);
        }
        cursor.close();
        return nombreEncontrado;
    }

    public long insertarPedido(String usuarioEmail, String joya, String muestra,
                               String grabado, String envio, String metodoPago, String total) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COL_USUARIO_EMAIL, usuarioEmail.trim().toLowerCase());
        values.put(COL_JOYA, joya);
        values.put(COL_MUESTRA, muestra);
        values.put(COL_GRABADO, grabado);
        values.put(COL_ENVIO, envio);
        values.put(COL_METODO_PAGO, metodoPago);
        values.put(COL_TOTAL, total);
        return db.insert(TABLA_PEDIDOS, null, values);
    }

    public List<String> obtenerPedidosPorUsuario(String usuarioEmail) {
        List<String> lista = new ArrayList<>();
        if (usuarioEmail == null || usuarioEmail.trim().isEmpty()) {
            return lista;
        }

        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(
                TABLA_PEDIDOS,
                null,
                "LOWER(" + COL_USUARIO_EMAIL + ") = ?",
                new String[]{usuarioEmail.trim().toLowerCase()},
                null,
                null,
                COL_ID + " DESC"
        );

        while (cursor.moveToNext()) {
            int id = cursor.getInt(cursor.getColumnIndexOrThrow(COL_ID));
            String joya = cursor.getString(cursor.getColumnIndexOrThrow(COL_JOYA));
            String muestra = cursor.getString(cursor.getColumnIndexOrThrow(COL_MUESTRA));
            String grabado = cursor.getString(cursor.getColumnIndexOrThrow(COL_GRABADO));
            String envio = cursor.getString(cursor.getColumnIndexOrThrow(COL_ENVIO));
            String pago = cursor.getString(cursor.getColumnIndexOrThrow(COL_METODO_PAGO));
            String total = cursor.getString(cursor.getColumnIndexOrThrow(COL_TOTAL));

            String detalle = "Pedido #" + id + "\n"
                    + "Joya: " + joya + "\n"
                    + "Muestra: " + muestra + "\n"
                    + "Grabado: " + grabado + "\n"
                    + "Envío: " + envio + "\n"
                    + "Pago: " + pago + "\n"
                    + "Total: " + total;
            lista.add(detalle);
        }
        cursor.close();
        return lista;
    }
}