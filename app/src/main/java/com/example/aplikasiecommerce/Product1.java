package com.example.aplikasiecommerce;

// Nama file: Product1.java
public class Product1 {

    // 1. Deklarasikan semua properti
    private final String brand;
    private final String name;
    private final String price;
    private final int imageResId;
    private final String description;

    // 2. Buat constructor untuk menginisialisasi semua properti
    // Ubah parameter keempat dari String imageUrl menjadi int imageResId
    public Product1(String brand, String name, String price, int imageResId, String description) {
        this.brand = brand;
        this.name = name;
        this.price = price;
        this.imageResId = imageResId;
        this.description = description;
    }

    // 3. Buat metode getter publik untuk setiap properti
    public String getBrand() {
        return brand;
    }

    public String getName() {
        return name;
    }

    public String getPrice() {
        return price;
    }

    // Ubah getter agar mengembalikan int
    public int getImageResId() {
        return imageResId;
    }

    public String getDescription() {
        return description;
    }


    // Metode equals(), hashCode(), dan toString() di bawah ini juga diperbarui
    // agar sesuai dengan perubahan properti.

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        Product1 product1 = (Product1) o;

        if (imageResId != product1.imageResId) return false;
        if (!brand.equals(product1.brand)) return false;
        if (!name.equals(product1.name)) return false;
        return price.equals(product1.price);
    }

    @Override
    public int hashCode() {
        int result = brand.hashCode();
        result = 31 * result + name.hashCode();
        result = 31 * result + price.hashCode();
        result = 31 * result + imageResId;
        return result;
    }

    @Override
    public String toString() {
        return "Product1{" +
                "brand='" + brand + '\'' +
                ", name='" + name + '\'' +
                ", price='" + price + '\'' +
                ", imageResId=" + imageResId +
                '}';
    }
}
