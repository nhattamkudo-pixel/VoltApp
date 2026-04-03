package com.example.voltapp.onboarding;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import androidx.appcompat.app.AppCompatActivity;
import com.example.voltapp.R;
import com.example.voltapp.auth.DangNhap; // Import màn hình khác gói

public class ManHinhCho extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_man_hinh_cho);

        new Handler().postDelayed(() -> {
            startActivity(new Intent(ManHinhCho.this, GioiThieu.class));
            finish();
        }, 3000);
    }
}