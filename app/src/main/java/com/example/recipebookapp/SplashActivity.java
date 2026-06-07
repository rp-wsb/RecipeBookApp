package com.example.recipebookapp;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ProgressBar;

import com.example.recipebookapp.login.LoginActivity;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

@SuppressLint("CustomSplashScreen")
public class SplashActivity extends Activity {
    private Button getStarted;
    private ProgressBar loader;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        getStarted = findViewById(R.id.getStarted);
        loader = findViewById(R.id.loader);

        ScheduledExecutorService scheduler = Executors.newSingleThreadScheduledExecutor();
        int SPLASH_DISPLAY_LENGTH = 5000;
        scheduler.schedule(new Runnable() {
            @Override
            public void run() {
                runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        loader.setVisibility(View.GONE);
                        getStarted.setVisibility(View.VISIBLE);
                    }
                });
            }
        }, SPLASH_DISPLAY_LENGTH, TimeUnit.MILLISECONDS);

        getStarted.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(getApplicationContext(), LoginActivity.class);
                startActivity(intent);
                finish();
            }
        });
    }
}