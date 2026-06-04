package com.example.intent_1;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    Button button_ex;
    Button button_imp;
    Button button_intentEkstra;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        button_ex = findViewById(R.id.button_explicit);
        button_imp = findViewById(R.id.button_implicit);
        button_intentEkstra = findViewById(R.id.button_extra);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    public void handleExplicit(View view) {
        Intent explicit = new Intent(this, Ekspedisi.class);
        startActivity(explicit);
    }

    public void handleImplicit(View view) {
        Intent list = new Intent(this, ListView.class);
        startActivity(list);
    }

    public void handleIntentExtra(View view) {
        Intent intent = new Intent(this, DialogMessage.class);
        startActivity(intent);
    }
}