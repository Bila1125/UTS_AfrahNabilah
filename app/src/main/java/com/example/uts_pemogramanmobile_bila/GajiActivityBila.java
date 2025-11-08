package com.example.uts_pemogramanmobile_bila;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.*;
import android.content.Intent;
import java.text.NumberFormat;
import java.util.Locale;

public class GajiActivityBila extends AppCompatActivity {

    EditText etNIK, etNama, etGajiPokok, etTunjanganJabatan, etHariKerja;
    TextView tvTunjanganMakan, tvTunjanganTransport, tvGajiKotor, tvGajiBersih;
    Button btnHitung, btnKembali;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_gaji_bila);

        etNIK = findViewById(R.id.etNIK);
        etNama = findViewById(R.id.etNama);
        etGajiPokok = findViewById(R.id.etGajiPokok);
        etTunjanganJabatan = findViewById(R.id.etTunjanganJabatan);
        etHariKerja = findViewById(R.id.etHariKerja);

        tvTunjanganMakan = findViewById(R.id.tvTunjanganMakan);
        tvTunjanganTransport = findViewById(R.id.tvTunjanganTransport);
        tvGajiKotor = findViewById(R.id.tvGajiKotor);
        tvGajiBersih = findViewById(R.id.tvGajiBersih);

        btnHitung = findViewById(R.id.btnHitung);
        btnKembali = findViewById(R.id.btnKembali);

        NumberFormat rupiah = NumberFormat.getCurrencyInstance(new Locale("in", "ID"));

        btnHitung.setOnClickListener(v -> {
            try {
                double gajiPokok = Double.parseDouble(etGajiPokok.getText().toString());
                double tunjanganJabatan = Double.parseDouble(etTunjanganJabatan.getText().toString());
                int hariKerja = Integer.parseInt(etHariKerja.getText().toString());

                double tunjanganMakan = hariKerja * 10000;
                double tunjanganTransport = hariKerja * 5000;
                double gajiKotor = gajiPokok + tunjanganJabatan + tunjanganMakan + tunjanganTransport;
                double pajak = gajiKotor * 0.10;
                double gajiBersih = gajiKotor - pajak;

                tvTunjanganMakan.setText("Tunjangan Makan: " + rupiah.format(tunjanganMakan));
                tvTunjanganTransport.setText("Tunjangan Transport: " + rupiah.format(tunjanganTransport));
                tvGajiKotor.setText("Gaji Kotor: " + rupiah.format(gajiKotor));
                tvGajiBersih.setText("Gaji Bersih: " + rupiah.format(gajiBersih));

            } catch (Exception e) {
                Toast.makeText(this, "Masukkan data dengan benar!", Toast.LENGTH_SHORT).show();
            }
        });

        btnKembali.setOnClickListener(v -> {
            startActivity(new Intent(GajiActivityBila.this, MainActivityBila.class));
            finish();
        });
    }
}
