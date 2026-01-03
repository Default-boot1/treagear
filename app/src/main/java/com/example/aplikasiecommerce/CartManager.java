package com.example.aplikasiecommerce;

import java.util.ArrayList;
import java.util.List;

// File: CartManager.java
// Ini adalah Singleton untuk mengelola data keranjang di seluruh aplikasi.
public class CartManager {

    // 1. Variabel statis untuk instance tunggal
    private static CartManager instance;
    private final List<CartItem> cartItems;

    // 2. Konstruktor privat agar tidak bisa dibuat dari luar
    private CartManager() {
        cartItems = new ArrayList<>();
    }

    // 3. Metode statis untuk mendapatkan satu-satunya instance
    public static synchronized CartManager getInstance() {
        if (instance == null) {
            instance = new CartManager();
        }
        return instance;
    }

    // 4. Metode untuk menambah produk ke keranjang
    public void addProduct(Product1 product) {
        // Cek apakah produk sudah ada di keranjang
        for (CartItem item : cartItems) {
            if (item.getProduct().getName().equals(product.getName())) {
                // Jika sudah ada, tambah kuantitasnya saja
                item.setQuantity(item.getQuantity() + 1);
                return; // Keluar dari fungsi
            }
        }
        // Jika produk belum ada, tambahkan sebagai item baru dengan kuantitas 1
        cartItems.add(new CartItem(product, 1));
    }

    // 5. Metode untuk mendapatkan semua item di keranjang
    public List<CartItem> getCartItems() {
        return cartItems;
    }

    // 6. Metode untuk menghitung total harga
    public int calculateTotalPrice() {
        int total = 0;
        for (CartItem item : cartItems) {
            // Hapus "Rp. " dan "." dari string harga, lalu konversi ke integer
            String priceString = item.getProduct().getPrice()
                    .replace("Rp. ", "")
                    .replace(".", "");
            int price = Integer.parseInt(priceString);
            total += price * item.getQuantity();
        }
        return total;
    }

    // Metode untuk mengosongkan keranjang (opsional, berguna setelah checkout)
    public void clearCart() {
        cartItems.clear();
    }
}

