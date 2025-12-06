package com.example.a20210305053_carrental;

import android.app.DatePickerDialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Calendar;
import java.util.concurrent.TimeUnit;

public class CarDetailActivity extends AppCompatActivity {

    TextView tvBrand, tvPrice, tvTotalPrice;
    ImageView imgCar;
    Button btnRent, btnStart, btnEnd;

    DatabaseHelper dbHelper;
    int carId, imageType;
    double dailyPrice;
    String currentUser;

    Calendar calendarStart, calendarEnd;

    // YENİ: Tarih seçildi mi kontrolü için bayrak
    boolean isDateSelected = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_car_detail);

        // --- Geri Oku ---
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Car Details");
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        // --- Bağlantılar ---
        tvBrand = findViewById(R.id.tvDetailBrand);
        tvPrice = findViewById(R.id.tvDetailPrice);
        tvTotalPrice = findViewById(R.id.tvTotalPrice);
        imgCar = findViewById(R.id.imgCarIcon);

        btnRent = findViewById(R.id.btnRent);
        btnStart = findViewById(R.id.btnStartDate);
        btnEnd = findViewById(R.id.btnEndDate);

        dbHelper = new DatabaseHelper(this);

        calendarStart = Calendar.getInstance();
        calendarEnd = Calendar.getInstance();

        // --- Verileri Al ---
        Intent intent = getIntent();
        carId = intent.getIntExtra("carId", -1);
        String brand = intent.getStringExtra("brand");
        String model = intent.getStringExtra("model");
        dailyPrice = intent.getDoubleExtra("price", 0);
        imageType = intent.getIntExtra("imageType", 0);
        currentUser = intent.getStringExtra("username");

        tvBrand.setText(brand + " " + model);
        tvPrice.setText("Daily Price: " + dailyPrice + " ₺");

        // YENİ: Başlangıçta fiyat 0 görünsün ve kullanıcıyı uyaralım
        tvTotalPrice.setText("Please Select a Date");

        setCarImage(imageType);

        // --- ADMIN KONTROLÜ ---
        if (currentUser != null && currentUser.equals("Admin")) {
            btnRent.setVisibility(View.GONE);
            btnStart.setEnabled(false);
            btnEnd.setEnabled(false);
            tvTotalPrice.setText("Admin Mode (İşlem Yapılamaz)");
        }

        // --- TARİH BUTONLARI ---
        btnStart.setOnClickListener(v -> showDatePicker(calendarStart, btnStart));
        btnEnd.setOnClickListener(v -> showDatePicker(calendarEnd, btnEnd));

        // --- KİRALA BUTONU ---

        btnRent.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (!isDateSelected) {
                    Toast.makeText(CarDetailActivity.this, "Please select a date first!", Toast.LENGTH_LONG).show();
                    return;
                }

                if (carId != -1) {
                    // YENİ: Seçilen Bitiş Tarihini String'e çevir (Gün/Ay/Yıl)
                    int day = calendarEnd.get(Calendar.DAY_OF_MONTH);
                    int month = calendarEnd.get(Calendar.MONTH) + 1;
                    int year = calendarEnd.get(Calendar.YEAR);
                    String dateString = day + "/" + month + "/" + year;

                    // Veritabanına Gönder (Tarih eklendi)
                    boolean success = dbHelper.rentCar(carId, currentUser, dateString);

                    if (success) {
                        Toast.makeText(CarDetailActivity.this, "Rented a car!", Toast.LENGTH_LONG).show();
                        Intent i = new Intent(CarDetailActivity.this, CarListActivity.class);
                        i.putExtra("username", currentUser);
                        i.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                        startActivity(i);
                    } else {
                        Toast.makeText(CarDetailActivity.this, "An error occurred!", Toast.LENGTH_SHORT).show();
                    }
                }
            }
        });
        Button btnBack = findViewById(R.id.btnBack);
        btnBack.setOnClickListener(v -> finish());

    }

    private void showDatePicker(Calendar calendar, Button button) {
        int year = calendar.get(Calendar.YEAR);
        int month = calendar.get(Calendar.MONTH);
        int day = calendar.get(Calendar.DAY_OF_MONTH);

        DatePickerDialog datePickerDialog = new DatePickerDialog(
                this,
                (view, selectedYear, selectedMonth, selectedDay) -> {
                    calendar.set(selectedYear, selectedMonth, selectedDay);
                    button.setText(selectedDay + "/" + (selectedMonth + 1) + "/" + selectedYear);

                    // Her tarih seçiminden sonra tekrar hesapla
                    calculateTotal();
                },
                year, month, day);

        datePickerDialog.getDatePicker().setMinDate(System.currentTimeMillis());
        datePickerDialog.show();
    }

    private void calculateTotal() {
        // İade, Alıştan önce mi?
        if (calendarEnd.before(calendarStart)) {
            tvTotalPrice.setText("Wrong Date Selection!");
            tvTotalPrice.setTextColor(android.graphics.Color.RED);
            isDateSelected = false; // YENİ: Tarih geçersiz, kiralamayı engelle
            return;
        }

        // Gün Farkı
        long diffMillis = calendarEnd.getTimeInMillis() - calendarStart.getTimeInMillis();
        long days = TimeUnit.MILLISECONDS.toDays(diffMillis);

        if (days < 1) days = 1;

        double total = days * dailyPrice;

        // Ekrana Yaz
        tvTotalPrice.setText("Total: " + total + " ₺ (" + days + " Day)");
        tvTotalPrice.setTextColor(android.graphics.Color.parseColor("#E91E63")); // Pembe renk

        // YENİ: Tarih ve hesaplama geçerli, artık kiralanabilir
        isDateSelected = true;
    }

    private void setCarImage(int type) {
        if (imgCar == null) return;
        switch (type) {
            case 0: imgCar.setImageResource(R.drawable.sedan); break;
            case 1: imgCar.setImageResource(R.drawable.siyah_sedan); break;
            case 2: imgCar.setImageResource(R.drawable.suv); break;
            case 3: imgCar.setImageResource(R.drawable.beyaz_suv); break;
            case 4: imgCar.setImageResource(R.drawable.beyaz_spor); break;
            case 5: imgCar.setImageResource(R.drawable.siyah_spor); break;
            default: imgCar.setImageResource(R.drawable.suv); break;
        }
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
            finish();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}