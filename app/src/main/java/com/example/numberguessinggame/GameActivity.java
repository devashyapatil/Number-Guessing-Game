package com.example.numberguessinggame;

import android.annotation.SuppressLint;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.card.MaterialCardView;

import java.util.ArrayList;
import java.util.Random;

public class GameActivity extends AppCompatActivity {

    // UI Elements
    private TextView textViewLeft, textViewLast, textViewHint, textViewSpecifyRange, textViewMode, textView4;
    private Button buttonConfirm;
    private EditText editTextGuess;
    private MaterialCardView cardViewInfo, cardViewMode, cardViewRange, cardViewGuess, cardViewChances, cardViewLastGuess, cardViewHint;
    private View bgLayer1, bgLayer2;
    private ConstraintLayout constraintLayoutInfo, constraintLayoutHelp;

    // Game variables
    boolean twoDigits, threedigits, fourDigits; // Mode flags
    Random r = new Random(); // Random number generator
    int random; // Random number to guess
    int remainingRight = 10; // Remaining chances
    ArrayList<Integer> guesslist = new ArrayList<>(); // Stores user's guesses
    int userattempt = 0; // Number of attempts made by user

    @SuppressLint("SetTextI18n")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Enable Edge-to-Edge layout
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_game);

        // Adjust padding for system bars (status/navigation)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Initialize UI elements
        textViewLeft = findViewById(R.id.textViewLeft); // Shows remaining chances
        textViewLast = findViewById(R.id.textViewLast); // Shows last guess
        textViewHint = findViewById(R.id.textViewHint); // Shows hint ("Too High"/"Too Low")
        buttonConfirm = findViewById(R.id.buttonConfirm); // Confirm guess button
        editTextGuess = findViewById(R.id.editTextGuess); // Input field for guess
        textViewMode = findViewById(R.id.textViewMode); // Shows selected mode
        textViewSpecifyRange = findViewById(R.id.textViewSpecifyRange); // Shows number range
        bgLayer1 = findViewById(R.id.bgLayer1); // Background layers for animation
        bgLayer2 = findViewById(R.id.bgLayer2);
        cardViewInfo = findViewById(R.id.cardViewInfo); // Card views for UI sections
        textView4 = findViewById(R.id.textView4);
        cardViewMode = findViewById(R.id.cardViewMode);
        cardViewRange = findViewById(R.id.cardViewRange);
        cardViewGuess = findViewById(R.id.cardViewGuess);
        cardViewChances = findViewById(R.id.cardViewChances);
        cardViewLastGuess = findViewById(R.id.cardViewLastGuess);
        cardViewHint = findViewById(R.id.cardViewHint);
        constraintLayoutInfo = findViewById(R.id.constraintLayoutInfo); // Info container
        constraintLayoutHelp = findViewById(R.id.constraintLayoutHelp); // Help container

        // Show elements with animation
        showWithAnimation(cardViewInfo, R.anim.fall_down_fade_zoom, 0, true);
        showWithAnimation(constraintLayoutInfo, R.anim.fall_down_fade_zoom, 50, true);
        showWithAnimation(bgLayer1, R.anim.rise_up_fade_zoom, 0, true);
        showWithAnimation(textView4, R.anim.fall_down_fade_zoom, 100, true);
        showWithAnimation(buttonConfirm, R.anim.rise_up_fade_zoom, 100, true);
        showWithAnimation(cardViewMode, R.anim.fall_down_fade_zoom, 150, true);
        showWithAnimation(cardViewGuess, R.anim.rise_up_fade_zoom, 150, true);
        showWithAnimation(cardViewRange, R.anim.fall_down_fade_zoom, 200, true);

        // Retrieve game mode from Intent extras
        twoDigits = getIntent().getBooleanExtra("two", false);
        threedigits = getIntent().getBooleanExtra("three", false);
        fourDigits = getIntent().getBooleanExtra("four", false);

        // Generate random number based on selected mode and set UI text
        if (twoDigits) {
            random = r.nextInt(90) + 10; // Random 2-digit number (10-99)
            textViewMode.setText("2-Digit Mode");
            textViewSpecifyRange.setText("Guess a number between 10 - 99");
        }
        if (threedigits) {
            random = r.nextInt(900) + 100; // Random 3-digit number (100-999)
            textViewMode.setText("3-Digit Mode");
            textViewSpecifyRange.setText("Guess a number between 100 - 999");
        }
        if (fourDigits) {
            random = r.nextInt(9000) + 1000; // Random 4-digit number (1000-9999)
            textViewMode.setText("4-Digit Mode");
            textViewSpecifyRange.setText("Guess a number between 1000 - 9999");
        }

        // Confirm button click listener
        buttonConfirm.setOnClickListener(new View.OnClickListener() {
            @SuppressLint("SetTextI18n")
            @Override
            public void onClick(View v) {

                // Get user's input
                String guess = editTextGuess.getText().toString();

                // Check if input is empty
                if (guess.equals("")) {
                    Toast.makeText(GameActivity.this, "Please enter a guess", Toast.LENGTH_LONG).show();
                    return;
                }

                int userguess = Integer.parseInt(guess); // Convert input to integer

                // Validate input according to mode
                if (twoDigits && (userguess < 10 || userguess > 99)) {
                    Toast.makeText(GameActivity.this, "Please enter a valid 2-digit number (10-99)", Toast.LENGTH_SHORT).show();
                    return;
                }
                if (threedigits && (userguess < 100 || userguess > 999)) {
                    Toast.makeText(GameActivity.this, "Please enter a valid 3-digit number (100-999)", Toast.LENGTH_SHORT).show();
                    return;
                }
                if (fourDigits && (userguess < 1000 || userguess > 9999)) {
                    Toast.makeText(GameActivity.this, "Please enter a valid 4-digit number (1000-9999)", Toast.LENGTH_SHORT).show();
                    return;
                }

                // Show help/feedback elements with animation
                showWithAnimation(bgLayer2, R.anim.rise_up_fade_zoom, 0);
                showWithAnimation(constraintLayoutHelp, R.anim.rise_up_fade_zoom, 50);
                showWithAnimation(cardViewChances, R.anim.rise_up_fade_zoom, 100);
                showWithAnimation(textViewLeft, R.anim.rise_up_fade_zoom, 150);
                showWithAnimation(cardViewLastGuess, R.anim.rise_up_fade_zoom, 200);
                showWithAnimation(textViewLast, R.anim.rise_up_fade_zoom, 250);
                showWithAnimation(cardViewHint, R.anim.rise_up_fade_zoom, 300);
                showWithAnimation(textViewHint, R.anim.rise_up_fade_zoom, 350);

                // Increment attempts and decrement remaining chances
                userattempt++;
                remainingRight--;

                // Add current guess to the list
                guesslist.add(userguess);

                // Update UI with last guess and remaining chances
                textViewLast.setText("Your Last Guess: " + guess);
                textViewLeft.setText("Your Chances Left: " + remainingRight);

                // Check if the guess is correct
                if (random == userguess) {
                    AlertDialog.Builder builder = new AlertDialog.Builder(GameActivity.this);
                    builder.setTitle("Number Guessing Game");
                    builder.setCancelable(false);
                    builder.setMessage("Congratulation, The Guess was " + random
                            + "\n\n You Guessed the number in " + userattempt
                            + " attempts. \n\n Your Guesses: " + guesslist
                            + " \n\n Would you like to Play Again ?");
                    builder.setPositiveButton("YES", new DialogInterface.OnClickListener() {
                        @Override
                        public void onClick(DialogInterface dialog, int which) {
                            Intent intent = new Intent(GameActivity.this, MainActivity.class);
                            startActivity(intent);
                            finish(); // Close current activity
                        }
                    });
                    builder.setNegativeButton("NO", new DialogInterface.OnClickListener() {
                        @Override
                        public void onClick(DialogInterface dialog, int which) {
                            // Exit the app completely
                            moveTaskToBack(true);
                            android.os.Process.killProcess(android.os.Process.myPid());
                            System.exit(1);
                        }
                    });

                    builder.create().show();
                }

                // Provide hints
                if (random < userguess) {
                    textViewHint.setText("Too high");
                }
                if (random > userguess) {
                    textViewHint.setText("Too Low");
                }

                // Check if user ran out of chances
                if (remainingRight == 0) {
                    AlertDialog.Builder builder = new AlertDialog.Builder(GameActivity.this);
                    builder.setTitle("Number Guessing Game");
                    builder.setCancelable(false);
                    builder.setMessage("Sorry, you are out of Chances"
                            + "\n\n My guess was " + random
                            + "\n\n Your Guesses: " + guesslist
                            + "\n\n Would you like to Play Again ?");
                    builder.setPositiveButton("YES", new DialogInterface.OnClickListener() {
                        @Override
                        public void onClick(DialogInterface dialog, int which) {
                            Intent intent = new Intent(GameActivity.this, MainActivity.class);
                            startActivity(intent);
                            finish(); // Close current activity
                        }
                    });
                    builder.setNegativeButton("NO", new DialogInterface.OnClickListener() {
                        @Override
                        public void onClick(DialogInterface dialog, int which) {
                            // Exit the app completely
                            moveTaskToBack(true);
                            android.os.Process.killProcess(android.os.Process.myPid());
                            System.exit(1);
                        }
                    });

                    builder.create().show();
                }

                // Clear input field for next guess
                editTextGuess.setText("");
            }
        });
    }

    // Original showWithAnimation method without force
    private void showWithAnimation(View view, int animRes, int delayMs) {
        showWithAnimation(view, animRes, delayMs, false);
    }

    // New showWithAnimation method with force option
    private void showWithAnimation(View view, int animRes, int delayMs, boolean force) {
        // Only animate if forced or view is not visible
        if (force || view.getVisibility() != View.VISIBLE) {
            view.setVisibility(View.VISIBLE);
            Animation anim = AnimationUtils.loadAnimation(GameActivity.this, animRes);
            anim.setStartOffset(delayMs); // Set animation delay
            view.startAnimation(anim); // Start the animation
        }
    }
}
