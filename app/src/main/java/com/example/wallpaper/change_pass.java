package com.example.wallpaper;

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

public class change_pass extends AppCompatActivity {
    TextInputEditText oldPass, newPass, confirmPass;
    AppCompatButton changeBtn;

    SharedPreferences prefs;
    SharedPreferences.Editor editor;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_change_pass);

        oldPass = findViewById(R.id.oldPass);
        newPass = findViewById(R.id.paswrd);
        confirmPass = findViewById(R.id.p2);
        changeBtn = findViewById(R.id.set);
        prefs = getSharedPreferences("AppLock", MODE_PRIVATE);
        editor = prefs.edit();

        changeBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String oldInput = oldPass.getText().toString();
                String newInput = newPass.getText().toString();
                String confirmInput = confirmPass.getText().toString();
                String savedPass = prefs.getString("password", "");

                if (!oldInput.equals(savedPass)) {
                    Toast.makeText(change_pass.this, "Old Password Incorrect", Toast.LENGTH_SHORT).show();
                    return;
                }
                if (!newInput.equals(confirmInput)) {
                    Toast.makeText(change_pass.this, "New Passwords Do Not Match", Toast.LENGTH_SHORT).show();
                    return;
                }
                editor.putString("password", newInput);
                editor.apply();
                Toast.makeText(change_pass.this, "Password Changed Successfully", Toast.LENGTH_SHORT).show();
                finish();
            }
        });
    }
}