package com.example.voltapp.home;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.voltapp.R;
import com.google.android.material.button.MaterialButton; // Nhớ có dòng import này nhé

public class ChiTietTramSac extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_chi_tiet_tram_sac);

        // --- 1. NHẬN DỮ LIỆU TỪ MÀN HÌNH BẢN ĐỒ GỬI SANG ---
        TextView txtTenTram = findViewById(R.id.TXT_TEN_TRAM_CHI_TIET);
        TextView txtTrangThai = findViewById(R.id.TXT_TRANG_THAI_CHI_TIET);
        TextView txtKhoangCach = findViewById(R.id.TXT_KHOANG_CACH_CHI_TIET);

        Intent intent = getIntent();
        String tenTramHienTai = "Trạm sạc"; // Biến lưu tạm để lát gửi sang màn Chỉ Đường

        if (intent != null) {
            String tenTram = intent.getStringExtra("TEN_TRAM");
            String trangThai = intent.getStringExtra("TRANG_THAI");
            String khoangCach = intent.getStringExtra("KHOANG_CACH");

            // Đổ dữ liệu lên giao diện
            if (tenTram != null && txtTenTram != null) {
                txtTenTram.setText(tenTram);
                tenTramHienTai = tenTram; // Lưu lại tên trạm
            }
            if (khoangCach != null && txtKhoangCach != null) txtKhoangCach.setText(khoangCach);
            if (trangThai != null && txtTrangThai != null) {
                txtTrangThai.setText(trangThai);
                // Nếu trạm Đầy thì báo màu Đỏ, Có sẵn thì màu Xanh
                if (trangThai.equals("Đầy")) {
                    txtTrangThai.setBackgroundColor(Color.parseColor("#FF4D4D"));
                } else {
                    txtTrangThai.setBackgroundColor(Color.parseColor("#00FF00"));
                }
            }
        }
        // -----------------------------------------------------

        // --- 2. XỬ LÝ NÚT CHỈ DẪN (BAY SANG MÀN HÌNH XE CHẠY) ---
        MaterialButton btnChiDan = findViewById(R.id.BTN_CHI_DAN_CHI_TIET);
        if (btnChiDan != null) {
            String finalTenTram = tenTramHienTai;
            btnChiDan.setOnClickListener(v -> {
                Intent intentChiDan = new Intent(ChiTietTramSac.this, ChiDanDuong.class);
                // Truyền tiếp tên trạm sang màn hình Chỉ đường
                intentChiDan.putExtra("TEN_TRAM_DICH", finalTenTram);
                startActivity(intentChiDan);
            });
        }
        // -----------------------------------------------------

        // Nút Back
        findViewById(R.id.BTN_BACK_CHI_TIET).setOnClickListener(v -> finish());

        // Nút Lưu trạm (Bookmark)
        findViewById(R.id.BTN_LUU_TRAM).setOnClickListener(v ->
                Toast.makeText(this, "Đã lưu trạm sạc!", Toast.LENGTH_SHORT).show()
        );

        // Ánh xạ 3 Nút Tabs
        TextView tabThongTin = findViewById(R.id.TAB_THONG_TIN);
        TextView tabChuanSac = findViewById(R.id.TAB_CHUAN_SAC);
        TextView tabDanhGia = findViewById(R.id.TAB_DANH_GIA);

        // Ánh xạ 3 Layout Nội dung tương ứng
        LinearLayout layoutThongTin = findViewById(R.id.LAYOUT_THONG_TIN);
        LinearLayout layoutChuanSac = findViewById(R.id.LAYOUT_CHUAN_SAC);
        LinearLayout layoutDanhGia = findViewById(R.id.LAYOUT_DANH_GIA);

        // Màu sắc
        int colorNeon = Color.parseColor("#00FF00");
        int colorGray = Color.parseColor("#808080");

        // Sự kiện khi bấm Tab THÔNG TIN
        if(tabThongTin != null) {
            tabThongTin.setOnClickListener(v -> {
                layoutThongTin.setVisibility(View.VISIBLE);
                layoutChuanSac.setVisibility(View.GONE);
                layoutDanhGia.setVisibility(View.GONE);
                tabThongTin.setTextColor(colorNeon);
                tabChuanSac.setTextColor(colorGray);
                tabDanhGia.setTextColor(colorGray);
            });
        }

        // Sự kiện khi bấm Tab CHUẨN SẠC
        if(tabChuanSac != null) {
            tabChuanSac.setOnClickListener(v -> {
                layoutThongTin.setVisibility(View.GONE);
                layoutChuanSac.setVisibility(View.VISIBLE);
                layoutDanhGia.setVisibility(View.GONE);
                tabThongTin.setTextColor(colorGray);
                tabChuanSac.setTextColor(colorNeon);
                tabDanhGia.setTextColor(colorGray);
            });
        }

        // Sự kiện khi bấm Tab ĐÁNH GIÁ
        if(tabDanhGia != null) {
            tabDanhGia.setOnClickListener(v -> {
                layoutThongTin.setVisibility(View.GONE);
                layoutChuanSac.setVisibility(View.GONE);
                layoutDanhGia.setVisibility(View.VISIBLE);
                tabThongTin.setTextColor(colorGray);
                tabChuanSac.setTextColor(colorGray);
                tabDanhGia.setTextColor(colorNeon);
            });
        }
    }
}