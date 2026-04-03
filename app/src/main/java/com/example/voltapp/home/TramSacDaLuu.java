package com.example.voltapp.home;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.example.voltapp.R;
import com.google.android.material.button.MaterialButton;

public class TramSacDaLuu extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tram_sac_da_luu);

        // 1. Nút Back trên cùng bên trái
        ImageView btnBack = findViewById(R.id.BTN_BACK_DA_LUU);
        if (btnBack != null) btnBack.setOnClickListener(v -> finish());

        // 2. Nút "Trang chủ" ở dưới Bottom Nav lùi về bản đồ
        TextView tabTrangChu = findViewById(R.id.TAB_TRANG_CHU);
        if (tabTrangChu != null) tabTrangChu.setOnClickListener(v -> finish());

        // 3. NÚT XEM CỦA THẺ TRÊN CÙNG (Trạm sạc số 1)
        // (ID trong XML đang là BTN_XEM_TRAM_2, mình giữ nguyên để bạn khỏi mất công sửa XML)
        MaterialButton btnXemTheDau = findViewById(R.id.BTN_XEM_TRAM_2);
        if (btnXemTheDau != null) {
            btnXemTheDau.setOnClickListener(v -> {
                Intent intent = new Intent(TramSacDaLuu.this, ChiTietTramSac.class);
                intent.putExtra("TEN_TRAM", "Trạm sạc số 1"); // Đã tráo thành 1
                intent.putExtra("TRANG_THAI", "Có sẵn");
                intent.putExtra("KHOANG_CACH", "📍 1.3 Km");
                startActivity(intent);
            });
        }

        // 4. NÚT XEM CỦA THẺ BÊN DƯỚI (Trạm sạc số 2)
        MaterialButton btnXemTheHai = findViewById(R.id.BTN_XEM_TRAM_1);
        if (btnXemTheHai != null) {
            btnXemTheHai.setOnClickListener(v -> {
                Intent intent = new Intent(TramSacDaLuu.this, ChiTietTramSac.class);
                intent.putExtra("TEN_TRAM", "Trạm sạc số 2"); // Đã tráo thành 2
                intent.putExtra("TRANG_THAI", "Đầy");
                intent.putExtra("KHOANG_CACH", "📍 1.9 Km");
                startActivity(intent);
            });
        }
    }
}