package com.example.voltapp.auth;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.voltapp.R;
import com.example.voltapp.vehicle.ChonHang; // Khai báo màn hình tiếp theo

public class XacThucOtp extends AppCompatActivity {

    private EditText otp1, otp2, otp3, otp4;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_xac_thuc_otp); // Nhớ tạo đúng tên file XML nhé

        // Ánh xạ 4 ô OTP
        otp1 = findViewById(R.id.OTP1);
        otp2 = findViewById(R.id.OTP2);
        otp3 = findViewById(R.id.OTP3);
        otp4 = findViewById(R.id.OTP4);

        // 1. Lệnh tự động tiến tới khi gõ số
        setupOtpForwarding();

        // 2. Lệnh tự động lùi lại khi bấm phím Xóa (Backspace)
        setupOtpBackspacing();
    }

    private void setupOtpForwarding() {
        otp1.addTextChangedListener(new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override public void onTextChanged(CharSequence s, int start, int before, int count) {
                if (s.length() == 1) otp2.requestFocus(); // Gõ xong ô 1 nhảy sang ô 2
            }
            @Override public void afterTextChanged(Editable s) {}
        });

        otp2.addTextChangedListener(new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override public void onTextChanged(CharSequence s, int start, int before, int count) {
                if (s.length() == 1) otp3.requestFocus(); // Gõ xong ô 2 nhảy sang ô 3
            }
            @Override public void afterTextChanged(Editable s) {}
        });

        otp3.addTextChangedListener(new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override public void onTextChanged(CharSequence s, int start, int before, int count) {
                if (s.length() == 1) otp4.requestFocus(); // Gõ xong ô 3 nhảy sang ô 4
            }
            @Override public void afterTextChanged(Editable s) {}
        });

        otp4.addTextChangedListener(new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override public void onTextChanged(CharSequence s, int start, int before, int count) {
                if (s.length() == 1) {
                    // GÕ XONG Ô SỐ 4 LÀ ĐỦ MÃ -> TỰ ĐỘNG CHUYỂN TRANG
                    Toast.makeText(XacThucOtp.this, "Xác thực thành công!", Toast.LENGTH_SHORT).show();
                    Intent intent = new Intent(XacThucOtp.this, ChonHang.class);
                    startActivity(intent);
                    finish(); // Đóng trang OTP lại
                }
            }
            @Override public void afterTextChanged(Editable s) {}
        });
    }

    private void setupOtpBackspacing() {
        // Xóa ở ô 2 thì lùi về ô 1
        otp2.setOnKeyListener((v, keyCode, event) -> {
            if (keyCode == KeyEvent.KEYCODE_DEL && event.getAction() == KeyEvent.ACTION_DOWN) {
                if (otp2.getText().toString().isEmpty()) {
                    otp1.requestFocus();
                }
            }
            return false;
        });

        // Xóa ở ô 3 thì lùi về ô 2
        otp3.setOnKeyListener((v, keyCode, event) -> {
            if (keyCode == KeyEvent.KEYCODE_DEL && event.getAction() == KeyEvent.ACTION_DOWN) {
                if (otp3.getText().toString().isEmpty()) {
                    otp2.requestFocus();
                }
            }
            return false;
        });

        // Xóa ở ô 4 thì lùi về ô 3
        otp4.setOnKeyListener((v, keyCode, event) -> {
            if (keyCode == KeyEvent.KEYCODE_DEL && event.getAction() == KeyEvent.ACTION_DOWN) {
                if (otp4.getText().toString().isEmpty()) {
                    otp3.requestFocus();
                }
            }
            return false;
        });
    }
}