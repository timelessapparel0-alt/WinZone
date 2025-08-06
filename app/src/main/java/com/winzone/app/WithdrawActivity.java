package com.winzone.app;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

public class WithdrawActivity extends AppCompatActivity {

    private EditText withdrawAmountEditText, upiIdEditText;
    private Button withdrawButton;

    private FirebaseAuth mAuth;
    private DatabaseReference userRef;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_withdraw);

        withdrawAmountEditText = findViewById(R.id.withdrawAmountEditText);
        upiIdEditText = findViewById(R.id.upiIdEditText);
        withdrawButton = findViewById(R.id.withdrawButton);

        mAuth = FirebaseAuth.getInstance();

        withdrawButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String amountStr = withdrawAmountEditText.getText().toString();
                String upiId = upiIdEditText.getText().toString();

                if (TextUtils.isEmpty(amountStr) || TextUtils.isEmpty(upiId)) {
                    Toast.makeText(WithdrawActivity.this, "Please enter all details", Toast.LENGTH_SHORT).show();
                    return;
                }

                int amount = Integer.parseInt(amountStr);
                if (amount < 10) {
                    Toast.makeText(WithdrawActivity.this, "Minimum withdrawal is 10 tokens", Toast.LENGTH_SHORT).show();
                    return;
                }

                if (mAuth.getCurrentUser() != null) {
                    String uid = mAuth.getCurrentUser().getUid();
                    userRef = FirebaseDatabase.getInstance().getReference("users").child(uid).child("tokens");

                    userRef.get().addOnCompleteListener(task -> {
                        if (task.isSuccessful()) {
                            Long currentTokens = task.getResult().getValue(Long.class);
                            if (currentTokens == null) currentTokens = 0L;

                            if (currentTokens >= amount) {
                                long newBalance = currentTokens - amount;
                                userRef.setValue(newBalance).addOnCompleteListener(updateTask -> {
                                    if (updateTask.isSuccessful()) {
                                        // Record withdrawal request (optional)
                                        FirebaseDatabase.getInstance().getReference("withdraw_requests")
                                            .push()
                                            .setValue(new WithdrawalRequest(uid, amount, upiId));

                                        Toast.makeText(WithdrawActivity.this, "Withdrawal request submitted!", Toast.LENGTH_LONG).show();
                                        finish();
                                    } else {
                                        Toast.makeText(WithdrawActivity.this, "Failed to update balance.", Toast.LENGTH_SHORT).show();
                                    }
                                });
                            } else {
                                Toast.makeText(WithdrawActivity.this, "Insufficient tokens", Toast.LENGTH_SHORT).show();
                            }
                        } else {
                            Toast.makeText(WithdrawActivity.this, "Error accessing balance", Toast.LENGTH_SHORT).show();
                        }
                    });
                } else {
                    Toast.makeText(WithdrawActivity.this, "User not logged in", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }

    // Simple POJO class for storing withdrawal data
    public static class WithdrawalRequest {
        public String uid;
        public int amount;
        public String upiId;

        public WithdrawalRequest() {}

        public WithdrawalRequest(String uid, int amount, String upiId) {
            this.uid = uid;
            this.amount = amount;
            this.upiId = upiId;
        }
    }
}
