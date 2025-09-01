package com.example.blooddonationapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class HomeActivity extends AppCompatActivity {

    Button btnRegisterDonor, btnFindDonor, btnRequestBlood, btnProfile;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        btnRegisterDonor = findViewById(R.id.btnRegisterDonor);
        btnFindDonor = findViewById(R.id.btnFindDonor);
        btnRequestBlood = findViewById(R.id.btnRequestBlood);
        btnProfile = findViewById(R.id.btnProfile);

        btnRegisterDonor.setOnClickListener(v -> {
            startActivity(new Intent(HomeActivity.this, RegisterDonorActivity.class));
        });

        btnFindDonor.setOnClickListener(v -> {
            // Replace with your actual activity
            startActivity(new Intent(HomeActivity.this, FindDonorActivity.class));
        });

        btnRequestBlood.setOnClickListener(v -> {
            // Replace with your actual activity
            startActivity(new Intent(HomeActivity.this, RequestBloodActivity.class));
        });

        btnProfile.setOnClickListener(v -> {
            // Replace with your actual activity
            startActivity(new Intent(HomeActivity.this, ProfileActivity.class));
        });
    }
}
