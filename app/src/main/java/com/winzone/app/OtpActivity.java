package com.winzone.app;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class OtpActivity extends AppCompatActivity {

    private EditText otpEditText;
    private Button verifyOtpButton;
    private String sentOtp = "123456"; // For demo/testing; replace with actual OTP logic if needed

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_otp);

        otpEditText = findViewById(R.id.otpEditText);
        verifyOtpButton = findViewById(R.id.verifyOtpButton);

        verifyOtpButton.setOnClickListener(v -> {
            String enteredOtp = otpEditText.getText().toString().trim();

            if (enteredOtp.isEmpty()) {
                Toast.makeText(OtpActivity.this, "Please enter the OTP", Toast.LENGTH_SHORT).show();
            } else if (enteredOtp.equals(sentOtp)) {
                Toast.makeText(OtpActivity.this, "OTP Verified!", Toast.LENGTH_SHORT).show();
                startActivity(new Intent(OtpActivity.this, HomeActivity.class));
                finish();
            } else {
                Toast.makeText(OtpActivity.this, "Invalid OTP", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
