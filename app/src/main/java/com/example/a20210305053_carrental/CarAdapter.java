package com.example.a20210305053_carrental;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

public class CarAdapter extends RecyclerView.Adapter<CarAdapter.CarViewHolder> {

    Context context;
    ArrayList<Car> carList;
    String currentUser; // Giriş yapan kullanıcı

    // Kurucu Metot
    public CarAdapter(Context context, ArrayList<Car> carList, String currentUser) {
        this.context = context;
        this.carList = carList;
        this.currentUser = currentUser;
    }

    @NonNull
    @Override
    public CarViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_car, parent, false);
        return new CarViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CarViewHolder holder, int position) {
        Car car = carList.get(position);

        // Marka ve Modeli Yaz
        holder.tvBrandModel.setText(car.getBrand() + " " + car.getModel());

        // --- RESİM SEÇİMİ (AddCarActivity'deki sıraya göre) ---
        switch (car.getImageType()) {
            case 0: // Beyaz Sedan
                holder.imgCarIcon.setImageResource(R.drawable.sedan);
                break;
            case 1: // Siyah Sedan
                holder.imgCarIcon.setImageResource(R.drawable.siyah_sedan);
                break;
            case 2: // Beyaz SUV
                holder.imgCarIcon.setImageResource(R.drawable.suv);
                break;
            case 3: // Siyah SUV
                holder.imgCarIcon.setImageResource(R.drawable.beyaz_suv);
                break;
            case 4: // Kırmızı Spor
                holder.imgCarIcon.setImageResource(R.drawable.beyaz_spor);
                break;
            case 5: // Mavi Spor
                holder.imgCarIcon.setImageResource(R.drawable.siyah_spor);
                break;
            default:
                holder.imgCarIcon.setImageResource(R.drawable.suv); // Varsayılan
                break;
        }

// --- 2. KİRALAMA DURUMU ---
        if (car.getIsRented() == 1) {
            // ARAÇ KİRALANMIŞ
            String kiralayan = car.getRentedBy();
            String tarih = car.getRentalEndDate(); // Tarihi aldık

            holder.tvPrice.setTextColor(android.graphics.Color.RED);
            holder.itemView.setOnClickListener(null);

            // 1. Durum: Admin bakıyorsa
            if (currentUser != null && currentUser.equals("Admin")) {
                holder.tvPrice.setText(kiralayan + " (" + tarih + " until the date)");
                holder.tvPrice.setTextSize(14);
            }
            // 2. Durum: Aracı KİRALAYAN bakıyorsa
            else if (currentUser != null && kiralayan.equals(currentUser)) {
                holder.tvPrice.setText("✅ The car you rented (" + tarih + " return)");
                holder.tvPrice.setTextColor(android.graphics.Color.BLUE);
                holder.tvPrice.setTextSize(16);
            }
            // 3. Durum: Başkası bakıyorsa (Müsaitlik Tarihini Görsün)
            else {
                holder.tvPrice.setText("Rented by someone else (" + tarih + " until the date");
                holder.tvPrice.setTextSize(16);
            }

        } else {
            // ARAÇ MÜSAİT (Eski kodun aynısı)
            holder.tvPrice.setText(car.getPrice() + " ₺ / Day");
            holder.tvPrice.setTextColor(android.graphics.Color.parseColor("#4CAF50"));
            holder.tvPrice.setTextSize(18);

            holder.itemView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent intent = new Intent(context, CarDetailActivity.class);
                    intent.putExtra("carId", car.getId());
                    intent.putExtra("brand", car.getBrand());
                    intent.putExtra("model", car.getModel());
                    intent.putExtra("price", car.getPrice());
                    intent.putExtra("imageType", car.getImageType());
                    intent.putExtra("username", currentUser);
                    context.startActivity(intent);
                }
            });
        }

        // --- SİLME İŞLEMİ (SADECE ADMIN YAPABİLİR) ---
        if (currentUser != null && currentUser.equals("Admin")) {

            // Eğer Admin ise uzun basma özelliğini aç
            holder.itemView.setOnLongClickListener(v -> {
                android.app.AlertDialog.Builder builder = new android.app.AlertDialog.Builder(context);
                builder.setTitle("Delete Car");
                builder.setMessage(car.getBrand()  + car.getModel() + "Do you want to delete the car?");

                builder.setPositiveButton("Yes", (dialog, which) -> {
                    DatabaseHelper db = new DatabaseHelper(context);
                    db.deleteCar(car.getId());

                    // Listeyi Güncelle
                    carList.remove(holder.getBindingAdapterPosition());
                    notifyItemRemoved(holder.getBindingAdapterPosition());

                    Toast.makeText(context, "Car deleted", Toast.LENGTH_SHORT).show();
                });

                builder.setNegativeButton("No", null);
                builder.show();
                return true;
            });

        } else {
            // Eğer Müşteri ise uzun basma özelliğini KAPAT
            holder.itemView.setOnLongClickListener(null);
        }

        // Animasyon eklemek istersen buraya ekle...
    }

    @Override
    public int getItemCount() {
        return carList.size();
    }

    // Görünüm Tutucu (ViewHolder)
    public static class CarViewHolder extends RecyclerView.ViewHolder {
        TextView tvBrandModel, tvPrice;
        ImageView imgCarIcon;

        public CarViewHolder(@NonNull View itemView) {
            super(itemView);
            tvBrandModel = itemView.findViewById(R.id.tvBrandModel);
            tvPrice = itemView.findViewById(R.id.tvPrice);
            imgCarIcon = itemView.findViewById(R.id.imgCarIcon);
        }
    }
}