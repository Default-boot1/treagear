package com.example.aplikasiecommerce;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;

public class ProductDetailActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_product_detail);

        // 1. Hubungkan View dengan variabel (Pastikan ID ini cocok dengan di XML)
        ImageView ivDetailImage = findViewById(R.id.iv_detail_product_image); // ID ini sudah benar
        TextView tvDetailBrand = findViewById(R.id.tv_detail_product_brand);
        TextView tvDetailName = findViewById(R.id.tv_detail_product_name);
        TextView tvDetailPrice = findViewById(R.id.tv_detail_product_price);
        TextView tvDetailDescription = findViewById(R.id.tv_detail_product_description);
        ImageButton btnBack = findViewById(R.id.btn_back);
        Button btnAddToCart = findViewById(R.id.btn_add_to_cart);


        // 2. Ambil data dari Intent
        Intent intent = getIntent();
        String name = intent.getStringExtra("PRODUCT_NAME");
        String brand = intent.getStringExtra("PRODUCT_BRAND");
        String price = intent.getStringExtra("PRODUCT_PRICE");
        int imageResId = intent.getIntExtra("PRODUCT_IMAGE_RES_ID", 0);
        String description = intent.getStringExtra("PRODUCT_DESCRIPTION");
        // Buat objek Product1 dari data yang diterima
        Product1 currentProduct = new Product1(brand, name, price, imageResId, description);


        // Menambahkan fungsi pada tombol
        btnBack.setOnClickListener(v -> finish());

        btnAddToCart.setOnClickListener(v -> {
            CartManager.getInstance().addProduct(currentProduct);
            String productName = name; // Gunakan variabel 'name' yang sudah ada
            Toast.makeText(
                    ProductDetailActivity.this,
                    productName + " telah ditambahkan ke keranjang!",
                    Toast.LENGTH_SHORT
            ).show();

            // TODO: Simpan data produk ke database keranjang

            // Buka halaman keranjang
            Intent cartIntent = new Intent(ProductDetailActivity.this, CartActivity.class);
            startActivity(cartIntent);
        });

        // 3. Tampilkan data ke View
        tvDetailName.setText(name);
        tvDetailBrand.setText(brand);
        tvDetailPrice.setText(price);

        if (imageResId != 0) {
            ivDetailImage.setImageResource(imageResId);
        }

        // Atur deskripsi
        if (description != null && !description.isEmpty()) {
            tvDetailDescription.setText(description);
        } else {
            tvDetailDescription.setText("Tidak ada deskripsi untuk produk ini.");
        }


    }
}
