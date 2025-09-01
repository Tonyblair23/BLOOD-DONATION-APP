package com.example.blooddonationapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class ProfileActivity extends AppCompatActivity {

    TextView tvName, tvBloodGroup, tvPhone, tvLocation;
    ImageView profileImage;
    Button btnEditProfile;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        tvName = findViewById(R.id.tvName);
        tvBloodGroup = findViewById(R.id.tvBloodGroup);
        tvPhone = findViewById(R.id.tvPhone);
        tvLocation = findViewById(R.id.tvLocation);
        profileImage = findViewById(R.id.profileImage);
        btnEditProfile = findViewById(R.id.btnEditProfile);

        // In real apps, get this data from database or shared preferences
        tvName.setText("Name: Tony Mageto");
        tvBloodGroup.setText("Blood Group: O+");
        tvPhone.setText("Phone: 0712345678");
        tvLocation.setText("Location: Nairobi");

        btnEditProfile.setOnClickListener(v -> {
            // Open edit profile screen (not implemented here)
            Intent intent = new Intent(ProfileActivity.this, EditProfileActivity.class);
            startActivity(intent);
        });
    }
}
