package com.winzone.app;

import android.app.Application;

public class WinZoneApp extends Application {
    @Override
    public void onCreate() {
        super.onCreate();
        // Optional: FirebaseApp.initializeApp(this);
    }
}
