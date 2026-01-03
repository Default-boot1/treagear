package com.example.aplikasiecommerce;


import android.content.Intent; // ▼▼▼ TAMBAHKAN BARIS INI ▼▼▼
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast; // ▼▼▼ TAMBAHKAN BARIS INI ▼▼▼
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.appbar.MaterialToolbar;
import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;

// File: CartActivity.java
public class CartActivity extends AppCompatActivity {
    private RecyclerView rvCartItems;
    private CartAdapter1 cartAdapter;
    private List<CartItem> cartItemList;
    private TextView tvTotalPrice;
    private Button btnCheckout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cart);


        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        rvCartItems = findViewById(R.id.rv_cart_items);
        tvTotalPrice = findViewById(R.id.tv_total_price);
        btnCheckout = findViewById(R.id.btn_checkout);

        // Blok kode ini sekarang akan berfungsi dengan benar setelah import ditambahkan
        btnCheckout.setOnClickListener(v -> {
            // Cek jika keranjang tidak kosong
            if (!cartItemList.isEmpty()) {
                Intent intent = new Intent(CartActivity.this, CheckoutActivity.class);
                startActivity(intent);
            } else {
                Toast.makeText(this, "Keranjang Anda kosong!", Toast.LENGTH_SHORT).show();
            }
        });

        toolbar.setNavigationOnClickListener(v -> finish());
        // --- Setup RecyclerView ---
        setupRecyclerView();
        updateTotal(); // Panggil pertama kali
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (cartAdapter != null) {
            cartAdapter.notifyDataSetChanged();
            updateTotal();
        }
    }

    private void setupRecyclerView() {
        // Ambil data dari CartManager, bukan membuat list baru
        cartItemList = CartManager.getInstance().getCartItems();
        cartAdapter = new CartAdapter1(cartItemList, this, this::updateTotal); // Kirim callback
        rvCartItems.setLayoutManager(new LinearLayoutManager(this));
        rvCartItems.setAdapter(cartAdapter);
    }


    public void updateTotal() {
        // Hitung total dari CartManager
        int total = CartManager.getInstance().calculateTotalPrice();
        int totalItems = cartItemList.size();

        // Format harga ke format mata uang Rupiah
        NumberFormat formatRupiah = NumberFormat.getCurrencyInstance(new Locale("in", "ID"));
        tvTotalPrice.setText(formatRupiah.format(total));
        btnCheckout.setText("Checkout (" + totalItems + ")");
    }

}
