package com.example.intent_1;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class Ekspedisi extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);

        setContentView(R.layout.activity_ekspedisi);

        // Inisialisasi
        EditText edtDari = findViewById(R.id.edtDari);
        EditText edtKe = findViewById(R.id.edtKe);
        EditText edtBerat = findViewById(R.id.edtBerat);
        RadioGroup radioGroup = findViewById(R.id.radioGroup);
        Button btnHitung = findViewById(R.id.btnHitung);
        Button btnClear = findViewById(R.id.btnClear);

        // Aksi tombol Hitung
        btnHitung.setOnClickListener(v -> {

            // Ambil input dari EditText
            String asal = edtDari.getText().toString();
            String tujuan = edtKe.getText().toString();
            String beratStr = edtBerat.getText().toString();

            // Validasi input (hindari crash & input kosong)
            if (asal.isEmpty() || tujuan.isEmpty() || beratStr.isEmpty()) {
                Toast.makeText(this, "Semua field harus diisi!", Toast.LENGTH_SHORT).show();
                return;
            }

            // Ambil radio button yang dipilih
            int selectedId = radioGroup.getCheckedRadioButtonId();

            // Jika tidak ada yang dipilih
            if (selectedId == -1) {
                Toast.makeText(this, "Pilih jenis paket terlebih dahulu!", Toast.LENGTH_SHORT).show();
                return;
            }

            // Ambil objek RadioButton yang dipilih
            RadioButton rb = findViewById(selectedId);

            try {
                // Konversi berat ke integer
                int w = Integer.parseInt(beratStr);

                // Buat Intent
                Intent intent = new Intent(Ekspedisi.this, TampilEkspedisi.class);

                // Kirim data ke activity berikutnya
                intent.putExtra("key", asal);
                intent.putExtra("key2", tujuan);
                intent.putExtra("key3", w);
                intent.putExtra("key4", rb.getText().toString());

                // Pindah ke activity berikutnya
                startActivity(intent);
            } catch (NumberFormatException e) {
                Toast.makeText(this, "Berat harus berupa angka!", Toast.LENGTH_SHORT).show();
            }
        });

        // Aksi tombol Clear
        btnClear.setOnClickListener(v -> {
            edtDari.setText("");
            edtKe.setText("");
            edtBerat.setText("");
            radioGroup.clearCheck();
        });
    }
}
