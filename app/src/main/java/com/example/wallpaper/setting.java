package com.example.wallpaper;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.RadioButton;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class setting extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_setting);

        RadioButton set=findViewById(R.id.btn1);
        RadioButton change=findViewById(R.id.btn2);
        RadioButton remove=findViewById(R.id.btn3);


        SharedPreferences prefs = getSharedPreferences("AppLock", MODE_PRIVATE);
        String savedPass = prefs.getString("password", null);

        remove.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                SharedPreferences.Editor editor = prefs.edit();
                editor.remove("password");
                editor.apply();
                Toast.makeText(setting.this, "Password Removed", Toast.LENGTH_SHORT).show();
            }
        });

        change.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if(savedPass == null || savedPass.isEmpty()) {
                    Toast.makeText(setting.this, "PLEASE SET PASSWORD", Toast.LENGTH_SHORT).show();
                } else {
                    Intent myIntent = new Intent(setting.this, change_pass.class);
                    startActivity(myIntent);
                }
            }
        });

        set.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent myIntent = new Intent(setting.this, set_pass.class);
                startActivity(myIntent);
            }
        });
    }
}