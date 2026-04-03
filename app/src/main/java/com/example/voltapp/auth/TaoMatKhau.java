package com.example.voltapp.auth;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.example.voltapp.R;
import com.example.voltapp.profile.HoanThienHoSo;
import com.google.android.material.button.MaterialButton;

public class TaoMatKhau extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tao_mat_khau);

        // Ánh xạ nút Hoàn thành
        MaterialButton btnHoanThanh = findViewById(R.id.BTN_HOAN_THANH);

        // Bấm nút thì nhảy sang trang Hoàn Thiện Hồ Sơ
        btnHoanThanh.setOnClickListener(v -> {
            startActivity(new Intent(TaoMatKhau.this, HoanThienHoSo.class));
        });
    }
}