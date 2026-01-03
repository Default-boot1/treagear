package com.example.aplikasiecommerce;

import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

// Nama file: MainActivity.java
public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Langsung arahkan ke LoginActivity1
        Intent intent = new Intent(this, LoginActivity1.class);
        startActivity(intent);

        // Tutup MainActivity agar tidak bisa kembali dengan tombol back
        finish();
    }
}
