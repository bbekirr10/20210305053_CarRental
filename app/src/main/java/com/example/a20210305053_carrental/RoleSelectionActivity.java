package com.example.a20210305053_carrental;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class RoleSelectionActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_role_selection);

        // Geri Okunu Aç (Ana sayfaya dönebilmek için)
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Seçim Yapın");
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        Button btnAdmin = findViewById(R.id.btnRoleAdmin);
        Button btnCustomer = findViewById(R.id.btnRoleCustomer);

        // Yönetici Seçilirse
        btnAdmin.setOnClickListener(v -> {
            Intent intent = new Intent(RoleSelectionActivity.this, LoginActivity.class);
            intent.putExtra("role", "admin"); // "Ben Adminim" bilgisini gönderiyoruz
            startActivity(intent);
        });

        // Müşteri Seçilirse
        btnCustomer.setOnClickListener(v -> {
            Intent intent = new Intent(RoleSelectionActivity.this, LoginActivity.class);
            intent.putExtra("role", "customer"); // "Ben Müşteriyim" bilgisini gönderiyoruz
            startActivity(intent);
        });
    }

    // Geri Okuna Basınca
    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
            finish();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}