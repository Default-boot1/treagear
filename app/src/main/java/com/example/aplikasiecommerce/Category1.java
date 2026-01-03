package com.example.aplikasiecommerce;

// Nama file: Category1.java
public class Category1 {

    // ▼▼▼ PERBAIKAN 1: Ubah tipe data properti ▼▼▼
    private final String name;
    private final int imageResId; // Dari String imageUrl menjadi int imageResId

    // ▼▼▼ PERBAIKAN 2: Ubah tipe data di konstruktor ▼▼▼
    public Category1(String name, int imageResId) {
        this.name = name;
        this.imageResId = imageResId;
    }

    // --- Buat getter yang sesuai ---
    public String getName() {
        return name;
    }

    // ▼▼▼ PERBAIKAN 3: Ubah getter untuk gambar ▼▼▼
    public int getImageResId() {
        return imageResId;
    }

    // Metode opsional di bawah ini juga diperbarui untuk konsistensi
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Category1 category1 = (Category1) o;
        if (imageResId != category1.imageResId) return false;
        return name.equals(category1.name);
    }

    @Override
    public int hashCode() {
        int result = name.hashCode();
        result = 31 * result + imageResId;
        return result;
    }

    @Override
    public String toString() {
        return "Category1{" +
                "name='" + name + '\'' +
                ", imageResId=" + imageResId +
                '}';
    }
}
