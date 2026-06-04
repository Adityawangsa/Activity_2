package com.example.intent_1;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class ListView extends AppCompatActivity {

    // Deklarasi komponen
    android.widget.ListView list_users;
    String[] users = {
            "Malang", "Kediri", "Surabaya", "Tulungagung", "Batu",
            "Pasuruan", "Probolinggo", "Bojonegoro", "Gresik", "Tuban",
            "Bandung", "Jakarta", "Semarang", "Jogja", "Cirebon", "Klaten", "Sumedang",
            "Sukabumi", "Bogor", "Banyuwangi", "Ngawi", "Madiun", "Purwakarta", "Purbalingga",
            "Jember", "Garut"
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_list_view);

        // Inisialisasi ListView
        list_users = findViewById(R.id.list_users);

        // Membuat ArrayAdapter
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                users
        );

        // Set adapter ke ListView
        list_users.setAdapter(adapter);

        // Event Klik Item
        list_users.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                String itemValue = (String) list_users.getItemAtPosition(position);
                Toast.makeText(ListView.this, "Pilihan Anda adalah : " + itemValue, Toast.LENGTH_LONG).show();
            }
        });

        // Pengaturan Insets untuk EdgeToEdge
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}
