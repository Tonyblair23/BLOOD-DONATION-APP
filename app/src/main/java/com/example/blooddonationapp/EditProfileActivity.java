package com.example.blooddonationapp;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class EditProfileActivity extends AppCompatActivity {

    EditText etEditName, etEditPhone, etEditLocation;
    Spinner spinnerEditBloodGroup;
    Button btnSaveProfile;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_profile);

        etEditName = findViewById(R.id.etEditName);
        etEditPhone = findViewById(R.id.etEditPhone);
        etEditLocation = findViewById(R.id.etEditLocation);
        spinnerEditBloodGroup = findViewById(R.id.spinnerEditBloodGroup);
        btnSaveProfile = findViewById(R.id.btnSaveProfile);

        // Set up blood group spinner
        String[] bloodGroups = {"Select Blood Group", "A+", "A-", "B+", "B-", "O+", "O-", "AB+", "AB-"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, bloodGroups);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerEditBloodGroup.setAdapter(adapter);

        // Optionally, populate fields with existing data (hardcoded here)
        etEditName.setText("Tony Mageto");
        etEditPhone.setText("0712345678");
        etEditLocation.setText("Nairobi");
        spinnerEditBloodGroup.setSelection(5); // Assuming O+ is at index 5

        btnSaveProfile.setOnClickListener(v -> saveProfile());
    }

    private void saveProfile() {
        String name = etEditName.getText().toString().trim();
        String phone = etEditPhone.getText().toString().trim();
        String location = etEditLocation.getText().toString().trim();
        String bloodGroup = spinnerEditBloodGroup.getSelectedItem().toString();

        if (name.isEmpty() || phone.isEmpty() || location.isEmpty() || bloodGroup.equals("Select Blood Group")) {
            Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        // Save to database or shared preferences (not implemented yet)
        Toast.makeText(this, "Profile Updated Successfully", Toast.LENGTH_SHORT).show();

        finish(); // Close activity and return to ProfileActivity
    }
}
