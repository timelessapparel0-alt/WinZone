package com.winzone.app;

import android.content.Intent;
import android.os.Bundle;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class HomeActivity extends AppCompatActivity {

    private Button btnFastTap, btnSpinner, btnWallet, btnTokenGenerator;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        btnFastTap = findViewById(R.id.btnFastTap);
        btnSpinner = findViewById(R.id.btnSpinner);
        btnWallet = findViewById(R.id.btnWallet);
        btnTokenGenerator = findViewById(R.id.btnTokenGenerator);

        // Load animation
        Animation slideUp = AnimationUtils.loadAnimation(this, R.anim.slide_up);
        btnFastTap.startAnimation(slideUp);
        btnSpinner.startAnimation(slideUp);
        btnWallet.startAnimation(slideUp);
        btnTokenGenerator.startAnimation(slideUp);

        btnFastTap.setOnClickListener(v -> startActivity(new Intent(this, FastTapGameActivity.class)));
        btnSpinner.setOnClickListener(v -> startActivity(new Intent(this, SpinnerGameActivity.class)));
        btnWallet.setOnClickListener(v -> startActivity(new Intent(this, WalletActivity.class)));
        btnTokenGenerator.setOnClickListener(v -> startActivity(new Intent(this, TokenGeneratorActivity.class)));
    }
}
