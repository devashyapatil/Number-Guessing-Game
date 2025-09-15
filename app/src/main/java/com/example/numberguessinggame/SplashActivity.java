package com.example.numberguessinggame;

import android.content.Intent;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class SplashActivity extends AppCompatActivity {

    // UI Elements
    private ImageView imageView; // App logo or splash image
    private TextView textView;   // App name or tagline

    // Animations for splash elements
    Animation animationimage;
    Animation animationtext;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Enable Edge-to-Edge layout for full-screen appearance
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_splash);

        // Handle system bars (status and navigation) to avoid overlapping content
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Initialize UI components
        imageView = findViewById(R.id.imageView); // Splash image/logo
        textView = findViewById(R.id.textView);   // Splash text/app name

        // Load animations from XML resources
        animationimage = AnimationUtils.loadAnimation(this, R.anim.image_animation); // Image animation
        animationtext = AnimationUtils.loadAnimation(this, R.anim.text_animation);   // Text animation

        // Apply animations to UI elements
        imageView.setAnimation(animationimage);
        textView.setAnimation(animationtext);

        // Start a countdown timer for the splash duration (3 seconds)
        new CountDownTimer(3000, 1000) { // total duration: 3000ms, tick interval: 1000ms
            @Override
            public void onTick(long millisUntilFinished) {
                // No action needed for each tick
            }

            @Override
            public void onFinish() {
                // After 3 seconds, start MainActivity and finish SplashActivity
                startActivity(new Intent(SplashActivity.this, MainActivity.class));
                finish(); // Close SplashActivity so user cannot return to it
            }
        }.start();
    }
}
