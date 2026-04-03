package com.example.voltapp.vehicle;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.example.voltapp.R;
import com.google.android.material.button.MaterialButton;

public class XacNhanXe extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_xac_nhan_xe);

        // Nút Back
        ImageView btnBack = findViewById(R.id.BTN_BACK_XAC_NHAN);
        btnBack.setOnClickListener(v -> finish());

        // Nhận dữ liệu truyền từ trang Chọn Model (Tuỳ chọn hiển thị lên TextView)
        String tenHang = getIntent().getStringExtra("TEN_HANG");
        String tenModel = getIntent().getStringExtra("TEN_MODEL");

        if (tenHang != null) {
            ((TextView) findViewById(R.id.TXT_HANG_XE_XAC_NHAN)).setText(tenHang);
            ((TextView) findViewById(R.id.TXT_MODEL_XE_XAC_NHAN)).setText(tenModel);
        }

        // Bấm "Thêm mới" -> Chuyển sang màn hình Loading hoàn tất
        MaterialButton btnThemMoi = findViewById(R.id.BTN_THEM_MOI_XE);
        btnThemMoi.setOnClickListener(v -> {
            startActivity(new Intent(XacNhanXe.this, ThietLapHoanTat.class));
        });
    }
}