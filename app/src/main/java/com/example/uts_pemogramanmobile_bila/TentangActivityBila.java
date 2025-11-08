package com.example.uts_pemogramanmobile_bila;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.Button;
import android.content.Intent;

public class TentangActivityBila extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tentang_bila);

        Button btnKembali = findViewById(R.id.btnKembaliTentang);
        btnKembali.setOnClickListener(v -> {
            startActivity(new Intent(TentangActivityBila.this, MainActivityBila.class));
            finish();
        });
    }
}
