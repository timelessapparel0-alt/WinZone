package com.winzone.app;

import android.os.Bundle;
import android.os.CountDownTimer;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class FastTapGameActivity extends AppCompatActivity {

    private TextView txtCountdown, txtScore;
    private Button btnTap;

    private int score = 0;
    private boolean isGameRunning = false;
    private CountDownTimer gameTimer;

    private Animation bounceAnim, zoomInAnim, fadeInAnim;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_fast_tap_game);

        txtCountdown = findViewById(R.id.txtCountdown);
        txtScore = findViewById(R.id.txtScore);
        btnTap = findViewById(R.id.btnTap);

        // Load animations
        bounceAnim = AnimationUtils.loadAnimation(this, R.anim.bounce);
        zoomInAnim = AnimationUtils.loadAnimation(this, R.anim.zoom_in);
        fadeInAnim = AnimationUtils.loadAnimation(this, R.anim.fade_in);

        // Animate on load
        btnTap.startAnimation(bounceAnim);
        txtCountdown.startAnimation(zoomInAnim);
        txtScore.startAnimation(fadeInAnim);

        btnTap.setOnClickListener(v -> {
            if (!isGameRunning) {
                startGame();
            } else {
                score++;
                txtScore.setText("Score: " + score);
                btnTap.startAnimation(bounceAnim); // bounce on every tap
            }
        });
    }

    private void startGame() {
        isGameRunning = true;
        score = 0;
        txtScore.setText("Score: 0");
        txtCountdown.setText("Time: 10");

        gameTimer = new CountDownTimer(10000, 1000) {
            int timeLeft = 10;

            @Override
            public void onTick(long millisUntilFinished) {
                timeLeft--;
                txtCountdown.setText("Time: " + timeLeft);
                txtCountdown.startAnimation(zoomInAnim); // Animate every second
            }

            @Override
            public void onFinish() {
                isGameRunning = false;
                txtCountdown.setText("Game Over!");
                txtCountdown.startAnimation(fadeInAnim);
            }
        }.start();
    }

    @Override
    protected void onDestroy() {
        if (gameTimer != null) {
            gameTimer.cancel();
        }
        super.onDestroy();
    }
}
