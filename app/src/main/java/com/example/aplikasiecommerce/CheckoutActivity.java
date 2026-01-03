package com.example.aplikasiecommerce;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.appbar.MaterialToolbar;

import java.text.NumberFormat;
import java.util.Locale;

public class CheckoutActivity extends AppCompatActivity {

    // ▼▼▼ PERBARUI DEKLARASI VIEW ▼▼▼
    private RecyclerView rvCheckoutItems;
    private TextView tvTotalPayment;
    private Button btnPayNow;
    private CheckoutAdapter checkoutAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_checkout);

        // Hubungkan Views
        MaterialToolbar toolbar = findViewById(R.id.toolbar_checkout);
        rvCheckoutItems = findViewById(R.id.rv_checkout_items); // <-- Ganti ke RecyclerView
        tvTotalPayment = findViewById(R.id.tv_total_payment);
        btnPayNow = findViewById(R.id.btn_pay_now);

        // Fungsikan tombol kembali di toolbar
        toolbar.setNavigationOnClickListener(v -> finish());

        // Panggil metode untuk setup RecyclerView dan total harga
        setupRecyclerView(); // <-- Panggil metode baru
        displayTotalPrice();

        // Fungsikan tombol "Bayar Sekarang"
        btnPayNow.setOnClickListener(v -> {
            Toast.makeText(this, "Pesanan berhasil dibuat!", Toast.LENGTH_LONG).show();
            CartManager.getInstance().clearCart();

            // Kembali ke HomeActivity dan bersihkan tumpukan activity
            Intent intent = new Intent(this, HomeActivity1.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(intent);
            finish();
        });
    }

    // ▼▼▼ BUAT METODE BARU INI ▼▼▼
    private void setupRecyclerView() {
        checkoutAdapter = new CheckoutAdapter(CartManager.getInstance().getCartItems());
        rvCheckoutItems.setLayoutManager(new LinearLayoutManager(this));
        rvCheckoutItems.setAdapter(checkoutAdapter);
    }

    // ▼▼▼ HAPUS METODE displayOrderSummary() YANG LAMA ▼▼▼
    /*
    private void displayOrderSummary() { ... }
    */

    private void displayTotalPrice() {
        int total = CartManager.getInstance().calculateTotalPrice();
        // Anda bisa menambahkan biaya pengiriman di sini jika ada
        // total += 15000; // Contoh biaya pengiriman
        NumberFormat formatRupiah = NumberFormat.getCurrencyInstance(new Locale("in", "ID"));
        tvTotalPayment.setText(formatRupiah.format(total));
    }
}
