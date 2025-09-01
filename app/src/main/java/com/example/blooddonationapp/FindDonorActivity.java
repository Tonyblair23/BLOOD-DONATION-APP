package com.example.blooddonationapp;


import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

import model.Donor;

public class FindDonorActivity extends AppCompatActivity {

    Spinner spinnerBloodGroup;
    EditText etLocation;
    Button btnSearch;
    RecyclerView recyclerViewDonors;

    List<Donor> allDonors = new ArrayList<>(); // Simulate database
    DonorAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_find_donor);

        spinnerBloodGroup = findViewById(R.id.spinnerBloodGroup);
        etLocation = findViewById(R.id.etLocation);
        btnSearch = findViewById(R.id.btnSearch);
        recyclerViewDonors = findViewById(R.id.recyclerViewDonors);

        // Spinner options
        String[] bloodGroups = {"A+", "A-", "B+", "B-", "AB+", "AB-", "O+", "O-"};
        spinnerBloodGroup.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, bloodGroups));

        // Simulated donor list
        loadDonors();

        adapter = new DonorAdapter(new ArrayList<>());
        recyclerViewDonors.setLayoutManager(new LinearLayoutManager(this));
        recyclerViewDonors.setAdapter(adapter);

        btnSearch.setOnClickListener(v -> {
            String group = spinnerBloodGroup.getSelectedItem().toString();
            String location = etLocation.getText().toString().trim().toLowerCase();

            List<Donor> filtered = new ArrayList<>();
            for (Donor d : allDonors) {
                if (d.getBloodGroup().equals(group) && d.getLocation().toLowerCase().contains(location)) {
                    filtered.add(d);
                }
            }

            adapter.updateList(filtered);
        });
    }

    private void loadDonors() {
        allDonors.add(new Donor("Tony", "A+", "Nairobi", "0712345678"));
        allDonors.add(new Donor("Joy", "O+", "Mombasa", "0798765432"));
        allDonors.add(new Donor("Brian", "B-", "Nairobi", "0721122334"));
        allDonors.add(new Donor("Anna", "A+", "Kisumu", "0733445566"));
    }
}
