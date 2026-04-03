package com.example.voltapp.home;

import android.app.Dialog;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.voltapp.R;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

public class ManHinhChinh extends AppCompatActivity {

    private boolean isListView = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_man_hinh_chinh);

        // 1. ÁNH XẠ CÁC VIEW QUAN TRỌNG
        FloatingActionButton fabToggle = findViewById(R.id.FAB_TOGGLE_VIEW);
        ScrollView layoutDanhSach = findViewById(R.id.LAYOUT_DANH_SACH_TRAM);
        LinearLayout panelThongTinTram = findViewById(R.id.PANEL_THONG_TIN_TRAM);

        // Các chữ bên trong Bảng Thông Tin
        TextView txtTenTram = findViewById(R.id.TXT_TEN_TRAM_MAP);
        TextView txtDiaChi = findViewById(R.id.TXT_DIA_CHI_MAP);
        TextView txtTrangThai = findViewById(R.id.TXT_TRANG_THAI_MAP);
        TextView txtKhoangCach = findViewById(R.id.TXT_KHOANG_CACH_MAP);

        // Các cái chốt trên bản đồ
        ImageView pinTram1 = findViewById(R.id.PIN_TRAM_1);
        ImageView pinTram2 = findViewById(R.id.PIN_TRAM_2);

        // 2. KHI BẤM VÀO CHỐT SỐ 1 (MÀU XANH)
        pinTram1.setOnClickListener(v -> {
            txtTenTram.setText("Trạm sạc số 1");
            txtTrangThai.setText("Có sẵn");
            txtTrangThai.setBackgroundColor(Color.parseColor("#00FF00")); // Màu Xanh Neon
            txtKhoangCach.setText("📍 1.3 Km");
            panelThongTinTram.setVisibility(View.VISIBLE);
        });

        // 3. KHI BẤM VÀO CHỐT SỐ 2 (MÀU ĐỎ)
        pinTram2.setOnClickListener(v -> {
            txtTenTram.setText("Trạm sạc số 2");
            txtTrangThai.setText("Đầy");
            txtTrangThai.setBackgroundColor(Color.parseColor("#FF4D4D")); // Màu Đỏ
            txtKhoangCach.setText("📍 1.9 Km");
            panelThongTinTram.setVisibility(View.VISIBLE);
        });

        // 4. NÚT CHUYỂN ĐỔI LIST / MAP
        fabToggle.setOnClickListener(v -> {
            if (isListView) {
                layoutDanhSach.setVisibility(View.GONE);
                fabToggle.setImageResource(android.R.drawable.ic_menu_sort_by_size);
                isListView = false;
            } else {
                layoutDanhSach.setVisibility(View.VISIBLE);
                panelThongTinTram.setVisibility(View.GONE);
                fabToggle.setImageResource(android.R.drawable.ic_menu_mapmode);
                isListView = true;
            }
        });

        // 5. BẤM VÀO TRẠM TRONG LIST -> LẬT VỀ BẢN ĐỒ VÀ HIỆN THÔNG TIN
        LinearLayout itemTram1 = findViewById(R.id.ITEM_TRAM_1);
        if (itemTram1 != null) {
            itemTram1.setOnClickListener(v -> {
                // Tự động gọi hiệu ứng như khi bấm vào Pin 1
                pinTram1.performClick();
                layoutDanhSach.setVisibility(View.GONE);
                fabToggle.setImageResource(android.R.drawable.ic_menu_sort_by_size);
                isListView = false;
            });
        }

        // 6. NÚT "XEM" BẮT DỮ LIỆU VÀ BAY SANG TRANG CHI TIẾT
        MaterialButton btnXemTram = findViewById(R.id.BTN_XEM_TRAM);
        if (btnXemTram != null) {
            btnXemTram.setOnClickListener(v -> {
                Intent intent = new Intent(ManHinhChinh.this, ChiTietTramSac.class);

                // Đóng gói chính xác dữ liệu đang hiển thị để gửi sang màn Chi Tiết
                intent.putExtra("TEN_TRAM", txtTenTram.getText().toString());
                intent.putExtra("TRANG_THAI", txtTrangThai.getText().toString());
                intent.putExtra("KHOANG_CACH", txtKhoangCach.getText().toString());

                startActivity(intent);
            });
        }

        // 7. SỰ KIỆN CHUYỂN SANG MÀN HÌNH "ĐÃ LƯU" (TỪ BOTTOM NAV)
        LinearLayout bottomNav = findViewById(R.id.BOTTOM_NAV);
        if (bottomNav != null) {
            // Lấy ra phần tử thứ 2 trong thanh Nav (Chỉ số 1 là nút "Đã lưu")
            View tabDaLuu = bottomNav.getChildAt(1);
            if (tabDaLuu != null) {
                tabDaLuu.setOnClickListener(v -> {
                    Intent intent = new Intent(ManHinhChinh.this, TramSacDaLuu.class);
                    startActivity(intent);
                });
            }
        }
    }
}