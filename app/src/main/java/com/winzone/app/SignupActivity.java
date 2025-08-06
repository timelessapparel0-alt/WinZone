package com.winzone.app;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.winzone.app.databinding.ActivitySignupBinding;

import java.util.HashMap;

public class SignupActivity extends AppCompatActivity {

    private ActivitySignupBinding binding;
    private FirebaseAuth mAuth;
    private DatabaseReference usersRef;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivitySignupBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        mAuth = FirebaseAuth.getInstance();
        usersRef = FirebaseDatabase.getInstance().getReference("users");

        binding.signupButton.setOnClickListener(v -> {
            String name = binding.nameEditText.getText().toString().trim();
            String phone = binding.phoneEditText.getText().toString().trim();

            if (TextUtils.isEmpty(name)) {
                binding.nameEditText.setError("Enter name");
                return;
            }
            if (TextUtils.isEmpty(phone) || phone.length() != 10) {
                binding.phoneEditText.setError("Enter valid 10-digit phone number");
                return;
            }

            Intent intent = new Intent(SignupActivity.this, OTPVerificationActivity.class);
            intent.putExtra("phoneNumber", phone);
            startActivity(intent);
        });
    }
}
