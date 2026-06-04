package com.example.intent_1;

import android.os.Bundle;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class TampilEkspedisi extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_tampil_ekspedisi);

        // Inisialisasi TextView
        TextView tvHeader = findViewById(R.id.tvHeader);
        TextView tvAsal = findViewById(R.id.tvAsal);
        TextView tvTujuan = findViewById(R.id.tvTujuan);
        TextView tvPaket = findViewById(R.id.tvPaket);
        TextView tvBerat = findViewById(R.id.tvBerat);
        TextView tvBiaya = findViewById(R.id.tvBiaya);

        // Ambil data dari Intent
        Bundle bundle = getIntent().getExtras();

        if (bundle != null) {
            String asal = bundle.getString("key");
            String tujuan = bundle.getString("key2");
            int berat = bundle.getInt("key3");
            String paket = bundle.getString("key4");

            // Tampilkan data ke TextView
            tvHeader.setText("Selamat Datang di JNP Express");
            tvAsal.setText("Kota Asal = " + asal);
            tvTujuan.setText("Kota Tujuan = " + tujuan);
            tvPaket.setText("Jenis Paket = " + paket);
            tvBerat.setText("Berat = " + berat);

            // Hitung Biaya
            int biaya = 0;
            if (paket != null) {
                if (paket.equalsIgnoreCase("Express")) {
                    biaya = berat * 15000;
                } else if (paket.equalsIgnoreCase("Reguler")) {
                    biaya = berat * 10000;
                } else {
                    biaya = berat * 8000;
                }
            }

            tvBiaya.setText("Biaya = " + biaya);
        }

        // Pengaturan Insets untuk EdgeToEdge
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}
