package com.example.uts_pemogramanmobile_bila;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.Button;
import android.content.Intent;

public class PetunjukActivityBila extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_petunjuk_bila);

        Button btnKembali = findViewById(R.id.btnKembaliPetunjuk);
        btnKembali.setOnClickListener(v -> {
            startActivity(new Intent(PetunjukActivityBila.this, MainActivityBila.class));
            finish();
        });
    }
}
