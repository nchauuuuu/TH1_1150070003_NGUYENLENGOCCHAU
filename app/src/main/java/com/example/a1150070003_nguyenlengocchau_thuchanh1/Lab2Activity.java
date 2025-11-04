package com.example.a1150070003_nguyenlengocchau_thuchanh1;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import com.example.a1150070003_nguyenlengocchau_thuchanh1.R;

public class Lab2Activity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lab2);

        Button btnBai1 = findViewById(R.id.btnBai1);
        Button btnBai2 = findViewById(R.id.btnBai2);
        Button btnBai3 = findViewById(R.id.btnBai3);
        Button btnBai4 = findViewById(R.id.btnBai4);

        btnBai1.setOnClickListener(v ->
                startActivity(new Intent(this, M001_ActSplash.class)));

        btnBai2.setOnClickListener(v ->
                startActivity(new Intent(this, M002_ActLoading.class)));

        btnBai3.setOnClickListener(v ->
                startActivity(new Intent(this, M003_ActProfile.class)));

        btnBai4.setOnClickListener(v ->
                startActivity(new Intent(this, Lab2Activity.class))); // hoặc giữ nguyên
    }
}
