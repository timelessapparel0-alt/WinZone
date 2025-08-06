package com.winzone.app;

import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

public class WalletActivity extends AppCompatActivity {

    private TextView tokenBalanceText;
    private FirebaseAuth mAuth;
    private DatabaseReference userRef;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_wallet);

        tokenBalanceText = findViewById(R.id.tokenBalanceText);
        mAuth = FirebaseAuth.getInstance();

        if (mAuth.getCurrentUser() != null) {
            String uid = mAuth.getCurrentUser().getUid();
            userRef = FirebaseDatabase.getInstance().getReference("users").child(uid);

            userRef.child("tokens").get().addOnCompleteListener(task -> {
                if (task.isSuccessful()) {
                    Long tokens = task.getResult().getValue(Long.class);
                    if (tokens != null) {
                        tokenBalanceText.setText("Tokens: " + tokens);
                    } else {
                        tokenBalanceText.setText("Tokens: 0");
                    }
                } else {
                    Toast.makeText(WalletActivity.this, "Failed to fetch tokens", Toast.LENGTH_SHORT).show();
                }
            });
        } else {
            tokenBalanceText.setText("Please login first.");
        }
    }
}
