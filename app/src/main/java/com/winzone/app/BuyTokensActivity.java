package com.winzone.app;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

public class BuyTokensActivity extends AppCompatActivity {

    private Spinner tokenAmountSpinner;
    private Button buyButton;

    private final Integer[] tokenOptions = {10, 50, 100, 500, 1000};

    private FirebaseAuth mAuth;
    private DatabaseReference userRef;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_buy_tokens);

        tokenAmountSpinner = findViewById(R.id.tokenAmountSpinner);
        buyButton = findViewById(R.id.buyButton);

        ArrayAdapter<Integer> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, tokenOptions);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        tokenAmountSpinner.setAdapter(adapter);

        mAuth = FirebaseAuth.getInstance();

        buyButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Integer selectedAmount = (Integer) tokenAmountSpinner.getSelectedItem();
                if (mAuth.getCurrentUser() != null) {
                    String uid = mAuth.getCurrentUser().getUid();
                    userRef = FirebaseDatabase.getInstance().getReference("users").child(uid).child("tokens");

                    userRef.get().addOnCompleteListener(task -> {
                        if (task.isSuccessful()) {
                            Long currentTokens = task.getResult().getValue(Long.class);
                            if (currentTokens == null) currentTokens = 0L;
                            long newTotal = currentTokens + selectedAmount;
                            userRef.setValue(newTotal).addOnCompleteListener(setTask -> {
                                if (setTask.isSuccessful()) {
                                    Toast.makeText(BuyTokensActivity.this, "Purchased " + selectedAmount + " tokens!", Toast.LENGTH_SHORT).show();
                                } else {
                                    Toast.makeText(BuyTokensActivity.this, "Failed to add tokens.", Toast.LENGTH_SHORT).show();
                                }
                            });
                        } else {
                            Toast.makeText(BuyTokensActivity.this, "Failed to fetch token balance.", Toast.LENGTH_SHORT).show();
                        }
                    });
                } else {
                    Toast.makeText(BuyTokensActivity.this, "User not logged in", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}
