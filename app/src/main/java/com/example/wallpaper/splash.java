package com.example.wallpaper;

import static android.content.Context.MODE_PRIVATE;

import static androidx.core.content.ContextCompat.startActivity;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class splash extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_splash);

        SharedPreferences prefs = getSharedPreferences("AppLock", MODE_PRIVATE);
        String savedPass = prefs.getString("password", null);


        if(savedPass == null || savedPass.isEmpty()){

            new Handler().postDelayed(new Runnable() {
                @Override
                public void run() {
                    Intent myIntent = new Intent(splash.this,MainActivity2.class);
                    startActivity(myIntent);
                    finish();
                }
            },1000);
        } else {
            new Handler().postDelayed(new Runnable() {
                @Override
                public void run() {
                    Intent myIntent = new Intent(splash.this,MainActivity.class);
                    startActivity(myIntent);
                    finish();
                }
            },1000);
        }

    }
}