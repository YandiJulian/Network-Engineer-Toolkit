package com.yandiyulyan.nocassistantpro.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

import com.yandiyulyan.nocassistantpro.R;

import com.yandiyulyan.nocassistantpro.preferences.SessionManager;

public class LoginActivity extends AppCompatActivity {

    Button btnLogin;
    SessionManager sessionManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        btnLogin = findViewById(R.id.btnLogin);
        btnLogin.setContentDescription(
                "Tombol Login");
        sessionManager = new SessionManager(this);

        btnLogin.setOnClickListener(v -> {

            sessionManager.setLogin(true);

            Intent intent =
                    new Intent(LoginActivity.this,
                            MainActivity.class);

            startActivity(intent);

            finish();

        });

    }
}