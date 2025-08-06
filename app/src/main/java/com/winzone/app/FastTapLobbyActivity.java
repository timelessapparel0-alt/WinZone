package com.winzone.app;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class FastTapLobbyActivity extends AppCompatActivity {

    private Button startGameButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_fast_tap_lobby);

        startGameButton = findViewById(R.id.startGameButton);

        startGameButton.setOnClickListener(v -> {
            Intent intent = new Intent(FastTapLobbyActivity.this, FastTapGameActivity.class);
            startActivity(intent);
        });
    }
}
