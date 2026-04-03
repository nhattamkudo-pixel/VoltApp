package com.example.voltapp.auth;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.example.voltapp.R;
import com.google.android.material.button.MaterialButton;

public class NhapSdt extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_nhap_sdt);

        // Ánh xạ nút "Tiếp tục"
        MaterialButton btnTiepTucSdt = findViewById(R.id.BTN_TIEP_TUC_SDT);

        // Lệnh chuyển sang màn hình Xác Thực OTP
        btnTiepTucSdt.setOnClickListener(v -> {
            Intent intent = new Intent(NhapSdt.this, XacThucOtp.class);
            startActivity(intent);
        });
    }
}