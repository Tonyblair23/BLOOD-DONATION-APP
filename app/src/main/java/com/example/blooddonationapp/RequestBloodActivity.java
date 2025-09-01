package com.example.blooddonationapp;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.blooddonationapp.R;

public class RequestBloodActivity extends AppCompatActivity {

    EditText etName, etPhone, etLocation;
    Spinner spinnerBloodGroup;
    Button btnSubmit;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_request_blood);

        etName = findViewById(R.id.etName);
        etPhone = findViewById(R.id.etPhone);
        etLocation = findViewById(R.id.etLocation);
        spinnerBloodGroup = findViewById(R.id.spinnerBloodGroup);
        btnSubmit = findViewById(R.id.btnSubmit);

        // Setup blood groups
        String[] bloodGroups = {"Select Blood Group", "A+", "A-", "B+", "B-", "O+", "O-", "AB+", "AB-"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, bloodGroups);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerBloodGroup.setAdapter(adapter);

        // Submit button action
        btnSubmit.setOnClickListener(v -> submitRequest());
    }

    private void submitRequest() {
        String name = etName.getText().toString().trim();
        String phone = etPhone.getText().toString().trim();
        String location = etLocation.getText().toString().trim();
        String bloodGroup = spinnerBloodGroup.getSelectedItem().toString();

        if (name.isEmpty() || phone.isEmpty() || location.isEmpty() || bloodGroup.equals("Select Blood Group")) {
            Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        // Save to Firebase, SQLite, or show confirmation (your backend here)
        Toast.makeText(this, "Blood Request Sent Successfully!", Toast.LENGTH_LONG).show();

        // Optionally clear fields
        etName.setText("");
        etPhone.setText("");
        etLocation.setText("");
        spinnerBloodGroup.setSelection(0);
    }
}
