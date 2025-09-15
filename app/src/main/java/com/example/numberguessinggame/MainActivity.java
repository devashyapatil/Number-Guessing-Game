package com.example.numberguessinggame;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.RadioButton;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.card.MaterialCardView;
import com.google.android.material.snackbar.Snackbar;

public class MainActivity extends AppCompatActivity {

    // UI elements
    Button buttonStart; // Start game button
    RadioButton radio2, radio3, radio4; // Radio buttons for selecting number of digits
    MaterialCardView myCardView, rulescardView1, rulescardView2, rulescardView3, cardViewrad2, cardViewrad3, cardViewrad4;
    View brownlayer, radio4bg_V, radio2and3bg_H; // Background layers and dividers
    ConstraintLayout constraintLayoutInfo; // Info container layout

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Enable Edge-to-Edge layout for modern UI
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        // Handle system bars (status bar, navigation bar) insets for proper padding
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Initialize UI components
        myCardView = findViewById(R.id.rulesCardView);
        constraintLayoutInfo = findViewById(R.id.constraintLayoutInfo);
        brownlayer = findViewById(R.id.bgLayer1);
        rulescardView1 = findViewById(R.id.rulescardView1);
        rulescardView2 = findViewById(R.id.rulescardView2);
        rulescardView3 = findViewById(R.id.rulescardView3);
        buttonStart = findViewById(R.id.buttonStart);
        radio4bg_V = findViewById(R.id.t_vertical);
        cardViewrad4 = findViewById(R.id.cardViewrad4);
        radio2and3bg_H = findViewById(R.id.t_horizontal);
        cardViewrad2 = findViewById(R.id.cardViewrad2);
        cardViewrad3 = findViewById(R.id.cardViewrad3);
        radio2 = findViewById(R.id.radio2);
        radio3 = findViewById(R.id.radio3);
        radio4 = findViewById(R.id.radio4);

        // Show elements with animations
        showWithAnimation(myCardView, R.anim.fall_down_fade_zoom, 0, true);
        showWithAnimation(constraintLayoutInfo, R.anim.fall_down_fade_zoom, 0, true);
        showWithAnimation(brownlayer, R.anim.rise_up_fade_zoom, 0, true);
        showWithAnimation(rulescardView1, R.anim.fall_down_fade_zoom, 50, true);
        showWithAnimation(buttonStart, R.anim.rise_up_fade_zoom, 50, true);
        showWithAnimation(radio4bg_V, R.anim.rise_up_fade_zoom, 100, true);
        showWithAnimation(cardViewrad4, R.anim.rise_up_fade_zoom, 150, true);
        showWithAnimation(rulescardView2, R.anim.fall_down_fade_zoom, 100, true);
        showWithAnimation(radio2and3bg_H, R.anim.rise_up_fade_zoom, 200, true);
        showWithAnimation(cardViewrad2, R.anim.rise_up_fade_zoom, 250, true);
        showWithAnimation(cardViewrad3, R.anim.rise_up_fade_zoom, 250, true);
        showWithAnimation(rulescardView3, R.anim.fall_down_fade_zoom, 250, true);

        // Setup radio buttons so only one can be selected at a time
        setupSingleSelection();

        // Set click listener for Start button
        buttonStart.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Prepare intent to start GameActivity
                Intent intent = new Intent(MainActivity.this, GameActivity.class);

                // Check if user selected a number of digits
                if (!radio2.isChecked() && !radio3.isChecked() && !radio4.isChecked()) {
                    // Show snackbar if no option selected
                    Snackbar.make(v, "Please select number of digits", Snackbar.LENGTH_LONG).show();
                } else {
                    // Pass selected number of digits to next activity
                    if (radio2.isChecked()) {
                        intent.putExtra("two", true);
                    }
                    if (radio3.isChecked()) {
                        intent.putExtra("three", true);
                    }
                    if (radio4.isChecked()) {
                        intent.putExtra("four", true);
                    }

                    // Start GameActivity
                    startActivity(intent);
                }
            }
        });
    }


    // Method to ensure only one radio button is checked at a time
    private void setupSingleSelection() {
        View.OnClickListener listener = v -> {
            // Uncheck all radio buttons first
            radio2.setChecked(false);
            radio3.setChecked(false);
            radio4.setChecked(false);

            // Check only the clicked radio button
            ((RadioButton) v).setChecked(true);
        };

        // Apply listener to all radio buttons
        radio2.setOnClickListener(listener);
        radio3.setOnClickListener(listener);
        radio4.setOnClickListener(listener);
    }

    // Method to show a view with animation and optional delay
    private void showWithAnimation(View view, int animRes, int delayMs, boolean force) {
        // Only animate if forced or view is not visible
        if (force || view.getVisibility() != View.VISIBLE) {
            view.setVisibility(View.VISIBLE);
            Animation anim = AnimationUtils.loadAnimation(MainActivity.this, animRes);
            anim.setStartOffset(delayMs); // Delay before animation starts
            view.startAnimation(anim); // Start the animation
        }
    }
}