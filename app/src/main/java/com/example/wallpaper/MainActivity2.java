package com.example.wallpaper;

import android.app.WallpaperManager;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.view.View;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity2 extends AppCompatActivity {
    Bitmap MainBitmap;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main2);

        AppCompatButton btn1=findViewById(R.id.b1);
        AppCompatButton btn2=findViewById(R.id.b2);
        AppCompatButton bLock=findViewById(R.id.b3);
        AppCompatButton bHome=findViewById(R.id.b4);
        AppCompatButton bBoth=findViewById(R.id.b5);
        ImageView img=findViewById(R.id.img);

        img.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent myIntent=new Intent(MainActivity2.this,setting.class);
                startActivity(myIntent);
            }
        });

        btn2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent intent=new Intent(Intent.ACTION_PICK);
                intent.setType("image/*");
                startActivityForResult(intent,14);
            }
        });
        btn1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent myIntent=new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
                startActivityForResult(myIntent,11);
            }
        });
        bHome.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if(MainBitmap != null){
                    try {
                        WallpaperManager wm =
                                WallpaperManager.getInstance(getApplicationContext());
                        wm.setBitmap(MainBitmap, null, true,
                                WallpaperManager.FLAG_SYSTEM);
                        Toast.makeText(MainActivity2.this, "Home Screen Set", Toast.LENGTH_SHORT).show();

                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }else{
                    Toast.makeText(MainActivity2.this, "First select image!", Toast.LENGTH_SHORT).show();
                }
            }
        });
        bLock.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(MainBitmap != null){

                    try {
                        WallpaperManager wm =
                                WallpaperManager.getInstance(getApplicationContext());
                        wm.setBitmap(MainBitmap, null, true,
                                WallpaperManager.FLAG_LOCK);
                        Toast.makeText(MainActivity2.this, "Lock Screen Set", Toast.LENGTH_SHORT).show();

                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }else{
                    Toast.makeText(MainActivity2.this, "First select image!", Toast.LENGTH_SHORT).show();
                }
            }
        });
        bBoth.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(MainBitmap != null){
                    try {
                        WallpaperManager wm =
                                WallpaperManager.getInstance(getApplicationContext());

                        wm.setBitmap(MainBitmap);

                        Toast.makeText(MainActivity2.this, "Both Screens Set", Toast.LENGTH_SHORT).show();

                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }else{
                    Toast.makeText(MainActivity2.this, "First select image!", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 14 && resultCode == RESULT_OK && data != null) {
            Uri imageUri = data.getData();
            try {
                MainBitmap = MediaStore.Images.Media.getBitmap(
                        this.getContentResolver(), imageUri);
                Toast.makeText(this, "Image Selected!", Toast.LENGTH_SHORT).show();

//Image select hondee hi wallpaper lag ju
//Buttons di zarurat nahi rahegi ❌
//                WallpaperManager wallpaperManager =
//                        WallpaperManager.getInstance(getApplicationContext());
//                wallpaperManager.setBitmap(MainBitmap);

            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        if (requestCode == 11 && resultCode == RESULT_OK && data != null) {
            MainBitmap = (Bitmap) data.getExtras().get("data");
            try {
                Toast.makeText(this, "Camera Image selected!", Toast.LENGTH_SHORT).show();

//                WallpaperManager wallpaperManager =
//                        WallpaperManager.getInstance(getApplicationContext());
//                wallpaperManager.setBitmap(MainBitmap);

            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}