package com.example.a20210305053_carrental;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    Button btnLogin, btnRegister;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnLogin = findViewById(R.id.btnMainLogin);
        btnRegister = findViewById(R.id.btnMainRegister);

        // Giriş Yap'a basınca LoginActivity'ye git
        btnLogin.setOnClickListener(v -> {
            startActivity(new Intent(MainActivity.this, RoleSelectionActivity.class));
        });

        // Kayıt Ol'a basınca RegisterActivity'ye git
        btnRegister.setOnClickListener(v -> {
            startActivity(new Intent(MainActivity.this, RegisterActivity.class));
        });
    }
}