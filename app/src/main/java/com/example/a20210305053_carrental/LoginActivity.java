package com.example.a20210305053_carrental;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {

    EditText etUser, etPass;
    Button btnLogin; // Kayıt butonu değişkenini sildik
    DatabaseHelper db;
    String selectedRole;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        // Geri Okunu Aç
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        etUser = findViewById(R.id.etUsername);
        etPass = findViewById(R.id.etPassword);
        btnLogin = findViewById(R.id.btnLogin);
        // btnRegisterPage = ... (Bu satırı sildik)

        db = new DatabaseHelper(this);

        // 1. ROLÜ AL VE BAŞLIĞI AYARLA
        selectedRole = getIntent().getStringExtra("role");

        if (selectedRole != null && selectedRole.equals("admin")) {
            // --- YÖNETİCİ MODU ---
            if (getSupportActionBar() != null) getSupportActionBar().setTitle("Admin Page");
            etUser.setHint("Admin UserName");
            // Artık butonu gizlememize gerek yok çünkü buton zaten yok :)
        } else {
            // --- MÜŞTERİ MODU ---
            if (getSupportActionBar() != null) getSupportActionBar().setTitle("Customer Login");
            etUser.setHint("Customer UserName");
        }

        // 2. GİRİŞ BUTONU MANTIĞI
        btnLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String user = etUser.getText().toString().trim();
                String pass = etPass.getText().toString().trim();

                if (selectedRole != null && selectedRole.equals("admin")) {
                    // --- SADECE ADMIN KONTROLÜ ---
                    if (user.equals("admin") && pass.equals("1234")) {
                        goDashboard("Admin");
                    } else {
                        Toast.makeText(LoginActivity.this, "Incorrect administrator information!", Toast.LENGTH_SHORT).show();
                    }
                } else {
                    // --- SADECE MÜŞTERİ KONTROLÜ ---
                    if (user.equals("admin")) {
                        Toast.makeText(LoginActivity.this, "Log in from the administrator login!", Toast.LENGTH_SHORT).show();
                    } else if (db.checkUser(user, pass)) {
                        goDashboard(user);
                    } else {
                        Toast.makeText(LoginActivity.this, "Username not found or password incorrect", Toast.LENGTH_SHORT).show();
                    }
                }
            }
        });
    }

    // Dashboard'a Yönlendirme Metodu
    void goDashboard(String username) {
        Toast.makeText(this, "Login successful", Toast.LENGTH_SHORT).show();
        Intent intent = new Intent(LoginActivity.this, DashboardActivity.class);
        intent.putExtra("username", username);
        startActivity(intent);
        finish();
    }

    // Geri Oku
    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
            finish();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}