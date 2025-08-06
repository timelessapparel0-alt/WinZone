package com.winzone.app;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class GameMenuActivity extends AppCompatActivity {

    private Button btnFastTap, btnSpinner, btnBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_game_menu);

        btnFastTap = findViewById(R.id.btnFastTap);
        btnSpinner = findViewById(R.id.btnSpinner);
        btnBack = findViewById(R.id.btnBack);

        btnFastTap.setOnClickListener(v -> {
            Intent intent = new Intent(GameMenuActivity.this, FastTapLobbyActivity.class);
            startActivity(intent);
        });

        btnSpinner.setOnClickListener(v -> {
            Intent intent = new Intent(GameMenuActivity.this, SpinnerGameActivity.class);
            startActivity(intent);
        });

        btnBack.setOnClickListener(v -> {
            finish(); // Go back to the previous screen (likely Home)
        });
    }
}
