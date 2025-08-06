package com.winzone.app;

import android.animation.ObjectAnimator;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.*;

import java.util.Random;

public class SpinnerGameActivity extends AppCompatActivity {

    private ImageView spinnerWheel;
    private Button spinButton;
    private TextView spinResultTextView, walletBalanceTextView, entryFeeTextView;

    private int walletBalance = 1000;
    private int entryFee = 100;

    private DatabaseReference userRef;
    private String uid;

    private final String[] outcomes = {"10", "50", "100", "0", "200", "500", "0", "1000"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_spinner_game);

        spinnerWheel = findViewById(R.id.spinnerWheel);
        spinButton = findViewById(R.id.spinButton);
        spinResultTextView = findViewById(R.id.spinResultTextView);
        walletBalanceTextView = findViewById(R.id.walletBalanceTextView);
        entryFeeTextView = findViewById(R.id.entryFeeTextView);

        uid = FirebaseAuth.getInstance().getCurrentUser().getUid();
        userRef = FirebaseDatabase.getInstance().getReference("users").child(uid);

        loadWallet();

        spinButton.setOnClickListener(v -> spinWheel());
    }

    private void loadWallet() {
        userRef.child("wallet").addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                Integer balance = snapshot.getValue(Integer.class);
                if (balance != null) {
                    walletBalance = balance;
                }
                walletBalanceTextView.setText("Wallet: " + walletBalance);
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                Toast.makeText(SpinnerGameActivity.this, "Failed to load wallet", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void spinWheel() {
        if (walletBalance < entryFee) {
            Toast.makeText(this, "Not enough tokens!", Toast.LENGTH_SHORT).show();
            return;
        }

        walletBalance -= entryFee;
        userRef.child("wallet").setValue(walletBalance);
        walletBalanceTextView.setText("Wallet: " + walletBalance);

        int angle = new Random().nextInt(3600) + 720;
        ObjectAnimator rotate = ObjectAnimator.ofFloat(spinnerWheel, "rotation", 0f, angle);
        rotate.setDuration(3000);
        rotate.start();

        spinnerWheel.postDelayed(() -> {
            String result = outcomes[new Random().nextInt(outcomes.length)];
            spinResultTextView.setText("Result: " + result + " tokens");

            int reward = Integer.parseInt(result);
            walletBalance += reward;
            userRef.child("wallet").setValue(walletBalance);
            walletBalanceTextView.setText("Wallet: " + walletBalance);

        }, 3200);
    }
}
