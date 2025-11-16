package com.habitusplus.ui.auth;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.habitusplus.databinding.ActivitySignUpBinding;

public class SignUpActivity extends AppCompatActivity {

    private ActivitySignUpBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivitySignUpBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // Botón Crear cuenta
        binding.btnSignUp.setOnClickListener(v -> registerUser());

        // Texto ¿Ya tienes una cuenta? -> Iniciar sesión
        binding.txtGoToLogin.setOnClickListener(v -> {
            startActivity(new Intent(this, LoginActivity.class));
            finish();
        });
    }

    private void registerUser() {

        String name = binding.edtName.getText().toString().trim();
        String email = binding.edtEmail.getText().toString().trim();
        String password = binding.edtPassword.getText().toString().trim();
        String confirm = binding.edtConfirmPassword.getText().toString().trim();

        if (TextUtils.isEmpty(name)) {
            binding.edtName.setError("Ingresa tu nombre");
            return;
        }

        if (TextUtils.isEmpty(email)) {
            binding.edtEmail.setError("Ingresa tu correo");
            return;
        }

        if (TextUtils.isEmpty(password)) {
            binding.edtPassword.setError("Ingresa tu contraseña");
            return;
        }

        if (password.length() < 6) {
            binding.edtPassword.setError("La contraseña debe tener mínimo 6 caracteres");
            return;
        }

        if (!password.equals(confirm)) {
            binding.edtConfirmPassword.setError("Las contraseñas no coinciden");
            return;
        }

        // Aquí más adelante agregaremos SQLite o Firebase
        Toast.makeText(this, "Cuenta creada correctamente", Toast.LENGTH_SHORT).show();

        startActivity(new Intent(this, LoginActivity.class));
        finish();
    }
}
