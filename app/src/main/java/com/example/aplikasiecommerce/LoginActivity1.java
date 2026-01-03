package com.example.aplikasiecommerce;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class LoginActivity1 extends AppCompatActivity {
    private static final String CORRECT_EMAIL = "treagroup@gmail.com";
    private static final String CORRECT_PASSWORD = "12345";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        Button btnlogin = findViewById(R.id.btn_login);
        EditText inputEmail = findViewById(R.id.inputEmail);
        EditText inputPassword = findViewById(R.id.inputPassword);

        btnlogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String email = inputEmail.getText().toString().trim();
                String password = inputPassword.getText().toString().trim();

                if (email.equals(CORRECT_EMAIL) && password.equals(CORRECT_PASSWORD)) {
                    Toast.makeText(LoginActivity1.this, "Login Berhasil!", Toast.LENGTH_SHORT).show();

                    Intent intent = new Intent(LoginActivity1.this, HomeActivity1.class);
                    intent.putExtra("LOGIN_STATUS", "SUCCESS");
                    startActivity(intent);

                    finish();

                } else {
                    Toast.makeText(
                            LoginActivity1.this,
                            "Email atau Kata Sandi Salah! Coba lagi.",
                            Toast.LENGTH_SHORT
                    ).show();
                }
            }
        });
    }
}
