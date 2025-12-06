package com.example.a20210305053_carrental;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.MenuItem;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

public class AddCarActivity extends AppCompatActivity {

    EditText etModel, etPrice;
    Spinner spinnerBrand, spinnerCarImage; // İki tane açılır liste
    Button btnSave;
    DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_car);

        // --- Geri Oku Ayarı ---
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Add a Car");
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        // --- Bağlantılar ---
        spinnerBrand = findViewById(R.id.spinnerBrands);      // XML'deki Marka Spinner ID'si
        spinnerCarImage = findViewById(R.id.spinnerCarImage); // XML'deki Resim Spinner ID'si
        etModel = findViewById(R.id.etModel);
        etPrice = findViewById(R.id.etPrice);
        btnSave = findViewById(R.id.btnSaveCar);

        dbHelper = new DatabaseHelper(this);

        // --- 1. SPINNER: MARKALAR ---
        String[] brands = {"Choose...", "Mercedes", "BMW", "Audi", "Volvo", "Toyota", "Honda", "Ford", "Fiat", "Renault", "Tesla", "Porsche", "Volkswagen"};
        ArrayAdapter<String> brandAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, brands);
        brandAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerBrand.setAdapter(brandAdapter);

        // --- 2. SPINNER: RESİM TİPLERİ ---
        // Bu sıraya göre CarAdapter'da switch-case yapacağız (0, 1, 2...)
        String[] carTypes = {"Beyaz Sedan", "Siyah Sedan", "Beyaz SUV", "Siyah SUV", "Kırmızı Spor", "Mavi Spor"};
        ArrayAdapter<String> imageAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, carTypes);
        imageAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerCarImage.setAdapter(imageAdapter);

        // --- KAYDET BUTONU ---
        btnSave.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Verileri Al
                String brand = spinnerBrand.getSelectedItem().toString();
                String model = etModel.getText().toString().trim();
                String priceStr = etPrice.getText().toString().trim();

                // Seçilen resmin sıra numarasını al (0, 1, 2...)
                int imageType = spinnerCarImage.getSelectedItemPosition();

                // Kontroller
                if (brand.equals("Choose...")) {
                    Toast.makeText(AddCarActivity.this, "Please choose a brand!", Toast.LENGTH_SHORT).show();
                    return;
                }
                if (TextUtils.isEmpty(model) || TextUtils.isEmpty(priceStr)) {
                    Toast.makeText(AddCarActivity.this, "Please fill the all blanks!", Toast.LENGTH_SHORT).show();
                    return;
                }

                double price = Double.parseDouble(priceStr);

                // Veritabanına Ekle
                boolean isInserted = dbHelper.addCar(brand, model, price, imageType);

                if (isInserted) {
                    Toast.makeText(AddCarActivity.this, "Car added successfully!", Toast.LENGTH_LONG).show();
                    finish(); // Listeye dön
                } else {
                    Toast.makeText(AddCarActivity.this, "Error: Registration failed.", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }

    // Geri Tuşu
    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
            finish();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}