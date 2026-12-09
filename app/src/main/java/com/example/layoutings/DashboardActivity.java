package com.example.layoutings;

import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class DashboardActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);
        setTitle("Layoutings");

        Button btnProfil = findViewById(R.id.btnProfilOrganisasi);
        Button btnRegister = findViewById(R.id.btnRegisterOnline);
        Button btnNilai = findViewById(R.id.btnNilaiWawancara);
        Button btnTentang = findViewById(R.id.btnTentangAplikasi);
        Button btnKomentar = findViewById(R.id.btnKomentar);

        btnProfil.setOnClickListener(v ->
                Toast.makeText(this, "Menu Profil Organisasi", Toast.LENGTH_SHORT).show());

        btnRegister.setOnClickListener(v ->
                Toast.makeText(this, "Menu Register Online", Toast.LENGTH_SHORT).show());

        btnNilai.setOnClickListener(v ->
                Toast.makeText(this, "Menu Nilai Wawancara", Toast.LENGTH_SHORT).show());

        btnTentang.setOnClickListener(v ->
                Toast.makeText(this, "Menu Tentang Aplikasi", Toast.LENGTH_SHORT).show());

        btnKomentar.setOnClickListener(v ->
                Toast.makeText(this, "Menu Komentar", Toast.LENGTH_SHORT).show());
    }
}