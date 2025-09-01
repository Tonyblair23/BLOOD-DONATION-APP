package com.example.blooddonationapp;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.ImageView;

import androidx.appcompat.app.AppCompatActivity;

public class SplashActivity extends AppCompatActivity {

    private static final int SPLASH_DURATION = 3000; // total time on splash

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        ImageView logo = findViewById(R.id.logoImage);

        // Fade in animation over 2 seconds
        logo.animate()
                .alpha(1f)
                .setDuration(2000)
                .setStartDelay(100) // optional delay before fade starts
                .start();


        // Proceed to MainActivity after splash duration
        new Handler().postDelayed(() -> {
            startActivity(new Intent(SplashActivity.this, SignUpActivity.class));
            finish();
        }, SPLASH_DURATION);
    }
}
