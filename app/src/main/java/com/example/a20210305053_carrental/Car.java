package com.example.a20210305053_carrental;

public class Car {
    int id;
    String brand;
    String model;
    double price;
    int isRented;
    int imageType;
    String rentedBy;
    String rentalEndDate;
    public Car(int id, String brand, String model, double price, int isRented, int imageType, String rentedBy,String rentalEndDate) {
        this.id = id;
        this.brand = brand;
        this.model = model;
        this.price = price;
        this.isRented = isRented; // YENİ
        this.imageType = imageType;
        this.rentedBy = rentedBy;
        this.rentalEndDate = rentalEndDate;
    }

    // Getter metodları (Verileri okumak için)
    public String getBrand() { return brand; }
    public String getModel() { return model; }
    public double getPrice() { return price; }
    public int getIsRented() { return isRented; }
    public int getImageType() { return imageType; }
    public String getRentedBy() { return rentedBy; }

    public int getId() { return id; }
    public String getRentalEndDate() { return rentalEndDate; }



}