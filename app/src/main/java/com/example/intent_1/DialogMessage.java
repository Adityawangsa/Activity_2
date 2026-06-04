package com.example.intent_1;

import android.os.Bundle;
import android.view.Gravity;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class DialogMessage extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_dialog_message);

        // Pengaturan Insets untuk EdgeToEdge
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Inisialisasi Button untuk memicu Dialog
        Button btnShowDialog = findViewById(R.id.btn_show_dialog);

        btnShowDialog.setOnClickListener(v -> {
            // Refactor Dialog Message dengan bagian-bagian berikut:
            // 1. Context: DialogMessage.this
            // 2. Title: "Belajar Android"
            // 3. Message: "Apakah Anda Mau Belajar Android?"
            // 4. setCancelable(true): User dapat keluar tanpa klik button
            
            new AlertDialog.Builder(DialogMessage.this)
                    .setTitle("Belajar Android")
                    .setMessage("Apakah Anda Mau Belajar Android?")
                    .setCancelable(true)
                    
                    // 5. setPositiveButton
                    .setPositiveButton("OK", (dialog, which) -> {
                        Toast.makeText(DialogMessage.this,
                                "Tampilan ketika tombol OK ditekan", Toast.LENGTH_SHORT).show();
                    })
                    
                    // 6. setNegativeButton
                    .setNegativeButton("Not OK", (dialog, which) -> {
                        Toast.makeText(DialogMessage.this,
                                "Tampilan ketika button Not OK diklik", Toast.LENGTH_SHORT).show();
                    })
                    
                    // 7. setNeutralButton
                    .setNeutralButton("Cancel", (dialog, which) -> {
                        Toast cancelToast = Toast.makeText(DialogMessage.this,
                                "Cancel sudah diklik", Toast.LENGTH_LONG);
                        cancelToast.setGravity(Gravity.TOP, 0, 50);
                        cancelToast.show();
                    })
                    .show();
        });
    }
}
