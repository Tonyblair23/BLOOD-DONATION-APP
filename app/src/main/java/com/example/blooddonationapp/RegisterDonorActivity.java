package com.example.blooddonationapp;


import android.os.Bundle;
import android.view.View;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

public class RegisterDonorActivity extends AppCompatActivity {

    EditText etName, etAge, etPhone, etLocation;
    RadioGroup rgGender;
    Spinner spinnerBloodGroup;
    Button btnRegister;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register_donor);

        // Initialize views
        etName = findViewById(R.id.etName);
        etAge = findViewById(R.id.etAge);
        etPhone = findViewById(R.id.etPhone);
        etLocation = findViewById(R.id.etLocation);
        rgGender = findViewById(R.id.rgGender);
        spinnerBloodGroup = findViewById(R.id.spinnerBloodGroup);
        btnRegister = findViewById(R.id.btnRegister);

        // Set blood group options
        String[] bloodGroups = {"Select Blood Group", "A+", "A-", "B+", "B-", "AB+", "AB-", "O+", "O-"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, bloodGroups);
        spinnerBloodGroup.setAdapter(adapter);

        // Button click listener
        btnRegister.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String name = etName.getText().toString();
                String age = etAge.getText().toString();
                String phone = etPhone.getText().toString();
                String location = etLocation.getText().toString();

                int selectedGenderId = rgGender.getCheckedRadioButtonId();
                RadioButton selectedGender = findViewById(selectedGenderId);
                String gender = (selectedGender != null) ? selectedGender.getText().toString() : "";

                String bloodGroup = spinnerBloodGroup.getSelectedItem().toString();

                // Basic validation
                if (name.isEmpty() || age.isEmpty() || phone.isEmpty() || location.isEmpty() ||
                        gender.isEmpty() || bloodGroup.equals("Select Blood Group")) {
                    Toast.makeText(RegisterDonorActivity.this, "Please fill in all fields", Toast.LENGTH_SHORT).show();
                } else {
                    // Save to database (later with Firebase or SQLite)
                    Toast.makeText(RegisterDonorActivity.this, "Donor Registered", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}
