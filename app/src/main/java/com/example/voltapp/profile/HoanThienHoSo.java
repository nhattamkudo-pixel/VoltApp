package com.example.voltapp.profile;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.example.voltapp.R;
import com.example.voltapp.vehicle.ChonXe;
import com.google.android.material.button.MaterialButton;

public class HoanThienHoSo extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_hoan_thien_ho_so);

        MaterialButton btnTiepTuc = findViewById(R.id.BTN_TIEP_TUC_HOSO);
        btnTiepTuc.setOnClickListener(v -> {
            startActivity(new Intent(HoanThienHoSo.this, ChonXe.class));
        });
    }
}