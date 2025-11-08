package com.example.uts_pemogramanmobile_bila;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.LinearLayout;

public class MainActivityBila extends AppCompatActivity {

    LinearLayout btnGaji, btnPetunjuk, btnTentang, btnExit;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main_bila);

        btnGaji = findViewById(R.id.btnGaji);
        btnPetunjuk = findViewById(R.id.btnPetunjuk);
        btnTentang = findViewById(R.id.btnTentang);
        btnExit = findViewById(R.id.btnExit);

        btnGaji.setOnClickListener(v -> startActivity(new Intent(this, GajiActivityBila.class)));
        btnPetunjuk.setOnClickListener(v -> startActivity(new Intent(this, PetunjukActivityBila.class)));
        btnTentang.setOnClickListener(v -> startActivity(new Intent(this, TentangActivityBila.class)));

        btnExit.setOnClickListener(v ->
                new AlertDialog.Builder(this)
                        .setTitle("Keluar Aplikasi")
                        .setMessage("Apakah kamu yakin ingin keluar?")
                        .setPositiveButton("Ya", (d, w) -> finishAffinity())
                        .setNegativeButton("Batal", null)
                        .show());
    }
}