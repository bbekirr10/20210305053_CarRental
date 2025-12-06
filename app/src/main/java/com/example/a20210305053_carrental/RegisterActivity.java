package com.example.a20210305053_carrental;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class RegisterActivity extends AppCompatActivity {
    EditText User, Password;
    Button btnRegister;
    DatabaseHelper db;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        User = findViewById(R.id.SignUser); // XML'deki id'lere dikkat
        Password = findViewById(R.id.SignPassword);
        btnRegister = findViewById(R.id.btnRegSave);
        db = new DatabaseHelper(this);

        btnRegister.setOnClickListener(v -> {
            String user = User.getText().toString();
            String pass = Password.getText().toString();

            if(user.equals("") || pass.equals("")) {
                Toast.makeText(this, "Fill the blanks", Toast.LENGTH_SHORT).show();
            } else {
                boolean check = db.registerUser(user, pass);
                if(check) {
                    Toast.makeText(this, "Registration Successful!", Toast.LENGTH_SHORT).show();
                    if (db.registerUser(user, pass)) {
                        Toast.makeText(this, "Registration Successful! Please login.", Toast.LENGTH_SHORT).show();

                        // Kayıttan sonra Giriş Ekranına gönder
                        Intent intent = new Intent(RegisterActivity.this, LoginActivity.class);
                        startActivity(intent);
                        finish();
                    }
                    finish(); // Giriş ekranına geri dön
                } else {
                    Toast.makeText(this, "Login Failed", Toast.LENGTH_SHORT).show();
                }
            }
        });

        // --- 1. GERİ OKUNU AKTİF ET ---
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Back"); // Başlık
            getSupportActionBar().setDisplayHomeAsUpEnabled(true); // Geri Oku
        }
    }

    // --- 2. OKA BASILINCA NE OLSUN? ---
    @Override
    public boolean onOptionsItemSelected(@NonNull android.view.MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
            finish(); // Sayfayı kapatır, bir önceki sayfaya (Login veya Main) atar
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}