package com.winzone.app;

import android.os.Bundle;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.FullScreenContentCallback;
import com.google.android.gms.ads.MobileAds;
import com.google.android.gms.ads.rewarded.*;

public class TokenGeneratorActivity extends AppCompatActivity {

    private RewardedAd rewardedAd;
    private Button btnWatchAd;
    private TextView txtTokens;
    private int tokens = 0;

    private Animation glowAnim, bounceAnim, fadeInAnim;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_token_generator);

        btnWatchAd = findViewById(R.id.btnWatchAd);
        txtTokens = findViewById(R.id.txtTokens);

        // Load animations
        glowAnim = AnimationUtils.loadAnimation(this, R.anim.glow);
        bounceAnim = AnimationUtils.loadAnimation(this, R.anim.bounce);
        fadeInAnim = AnimationUtils.loadAnimation(this, R.anim.fade_in);

        // Start entry animations
        btnWatchAd.startAnimation(glowAnim);
        txtTokens.startAnimation(fadeInAnim);

        MobileAds.initialize(this, initializationStatus -> loadRewardedAd());

        btnWatchAd.setOnClickListener(view -> {
            btnWatchAd.startAnimation(bounceAnim); // Animate on click
            if (rewardedAd != null) {
                rewardedAd.show(TokenGeneratorActivity.this, rewardItem -> {
                    tokens += 10;
                    txtTokens.setText("Tokens: " + tokens);
                    Toast.makeText(this, "You earned 10 tokens!", Toast.LENGTH_SHORT).show();
                    loadRewardedAd();
                });
            } else {
                Toast.makeText(this, "Ad not ready yet.", Toast.LENGTH_SHORT).show();
                loadRewardedAd();
            }
        });
    }

    private void loadRewardedAd() {
        AdRequest adRequest = new AdRequest.Builder().build();
        RewardedAd.load(this, "ca-app-pub-3940256099942544/5224354917", adRequest,
                new RewardedAdLoadCallback() {
                    @Override
                    public void onAdLoaded(@NonNull RewardedAd ad) {
                        rewardedAd = ad;
                        rewardedAd.setFullScreenContentCallback(new FullScreenContentCallback() {
                            @Override
                            public void onAdDismissedFullScreenContent() {
                                rewardedAd = null;
                                loadRewardedAd();
                            }

                            @Override
                            public void onAdFailedToShowFullScreenContent(AdError adError) {
                                rewardedAd = null;
                            }
                        });
                    }

                    @Override
                    public void onAdFailedToLoad(@NonNull LoadAdError loadAdError) {
                        rewardedAd = null;
                    }
                });
    }
}
