package com.example.wallpaper;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.textfield.TextInputEditText;

public class set_pass extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_set_pass);

        TextInputEditText editTextPassword = findViewById(R.id.p1);
        TextInputEditText editTextConfirmPassword = findViewById(R.id.p2);
        AppCompatButton set = findViewById(R.id.set);

        set.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                SharedPreferences prefs = getSharedPreferences("AppLock", MODE_PRIVATE);
                SharedPreferences.Editor editor = prefs.edit();

                String pass = editTextPassword.getText().toString();
                editor.putString("password", pass);
                editor.apply();
                Toast.makeText(set_pass.this, "PASSWORD SET", Toast.LENGTH_SHORT).show();
//                Intent intent = new Intent(set_pass.this, MainActivity2.class);
//                startActivity(intent);
                finish();
            }
        });


    }
}