package com.example.a20210305053_carrental;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class DashboardActivity extends AppCompatActivity {

    Button btnList, btnAdd;
    TextView tvWelcome;

    @Override
    protected void onCreate(Bundle savedInstanceState) {


        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        btnList = findViewById(R.id.btnDashList);
        btnAdd = findViewById(R.id.btnDashAdd);
        tvWelcome = findViewById(R.id.tvWelcomeUser);

        // Giriş yapan ismi al
        String user = getIntent().getStringExtra("username");
        if(user != null) {
            tvWelcome.setText("Welcome, " + user);
        }

        // Admin Kontrolü
        if (user != null && user.equals("Admin")) {
            btnAdd.setVisibility(View.VISIBLE);
        } else {
            btnAdd.setVisibility(View.GONE);
        }

        btnList.setOnClickListener(v -> {
            Intent intent = new Intent(DashboardActivity.this, CarListActivity.class);
            intent.putExtra("username", user);
            startActivity(intent);
        });

        btnAdd.setOnClickListener(v -> {
            startActivity(new Intent(DashboardActivity.this, AddCarActivity.class));
        });

        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Control Panel");
        }

    }

    @Override
    public boolean onCreateOptionsMenu(android.view.Menu menu) {
        getMenuInflater().inflate(R.menu.menu, menu);
        return true;
    }

    // 2. MENÜYE TIKLANINCA NE OLSUN?
    @Override
    public boolean onOptionsItemSelected(android.view.MenuItem item) {
        if (item.getItemId() == R.id.action_logout) {

            // Çıkış Yap İşlemi
            android.widget.Toast.makeText(this, "Exiting...", android.widget.Toast.LENGTH_SHORT).show();

            // Ana Karşılama Ekranına (MainActivity) Dön
            Intent intent = new Intent(DashboardActivity.this, MainActivity.class);

            // Geri tuşuna basınca tekrar girişli sayfaya dönmesin diye geçmişi siliyoruz
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);

            startActivity(intent);
            finish(); // Bu sayfayı öldür
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

}