package com.example.voltapp.auth;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.voltapp.R;
import com.google.android.material.button.MaterialButton;

public class DangNhap extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dang_nhap);

        MaterialButton btnSdt = findViewById(R.id.BTN_DANG_NHAP_SDT);
        btnSdt.setOnClickListener(v -> {
            Toast.makeText(this, "Đang chuyển sang màn hình nhập SĐT...", Toast.LENGTH_SHORT).show();
            startActivity(new Intent(DangNhap.this, NhapSdt.class));
        });
    }
}