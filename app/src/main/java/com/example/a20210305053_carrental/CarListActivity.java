package com.example.a20210305053_carrental;

import android.database.Cursor;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

public class CarListActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    DatabaseHelper dbHelper;
    ArrayList<Car> carList;
    CarAdapter adapter;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_car_list);
        String currentUser = getIntent().getStringExtra("username");
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("List Cars");
            getSupportActionBar().setDisplayHomeAsUpEnabled(true); // SOL ÜSTE OK KOYAR
        }

        recyclerView = findViewById(R.id.recyclerView);
        dbHelper = new DatabaseHelper(this);
        carList = new ArrayList<>();

        loadData(); // Verileri yükle

        // Adaptörü ayarla
        adapter = new CarAdapter(this, carList,currentUser);
        recyclerView.setAdapter(adapter);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));


    }

    void loadData() {
        Cursor cursor = dbHelper.getAllCars();
        if (cursor.getCount() == 0) {
            Toast.makeText(this, "There are no cars registered yet!", Toast.LENGTH_SHORT).show();
        } else {
            while (cursor.moveToNext()) {
                // Veritabanından satır satır okuyoruz
                // 0: id, 1: brand, 2: model, 3: price
                int id = cursor.getInt(0);
                String brand = cursor.getString(1);
                String model = cursor.getString(2);
                double price = cursor.getDouble(3);
                int imageType = cursor.getInt(4);
                int isRented = cursor.getInt(5);
                String rentedBy = cursor.getString(6);
                String rentalEndDate = cursor.getString(7);
                carList.add(new Car(id, brand, model, price,isRented,imageType,rentedBy,rentalEndDate));
            }
        }

    }

    @Override
    public boolean onOptionsItemSelected(@NonNull android.view.MenuItem item) {
        // Sol üstteki oka (android.R.id.home) basıldıysa
        if (item.getItemId() == android.R.id.home) {
            finish(); // Bu sayfayı kapat, alttaki sayfaya (Dashboard) dön
            return true;
        }
        return super.onOptionsItemSelected(item);
    }


}