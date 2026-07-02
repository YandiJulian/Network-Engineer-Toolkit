package com.yandiyulyan.nocassistantpro.activities;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;

import androidx.appcompat.app.AppCompatActivity;

import com.yandiyulyan.nocassistantpro.R;

import com.yandiyulyan.nocassistantpro.preferences.SessionManager;

public class SplashActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);
        SessionManager sessionManager = new SessionManager(this);

        new Handler().postDelayed(() -> {

            Intent intent;

            if (sessionManager.isLogin()) {

                intent = new Intent(
                        SplashActivity.this,
                        MainActivity.class);

            } else {

                intent = new Intent(
                        SplashActivity.this,
                        LoginActivity.class);

            }

            startActivity(intent);

            finish();

        }, 2000);

    }
}