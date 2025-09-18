package com.example.eventapp;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity2 extends AppCompatActivity {
    TextView longDesc,location;
    ImageView image;
    int imgRes;
    Button powrot;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main2);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        longDesc = findViewById(R.id.longDesc);
        location = findViewById(R.id.location);
        powrot = findViewById(R.id.button2);
        image = findViewById(R.id.imageView2);

        Intent intent = getIntent();
        String LongDesc = intent.getStringExtra("longDesc");
        String Location = intent.getStringExtra("location");
        longDesc.setText(LongDesc);
        location.setText(Location);
        powrot.setText(getResources().getText(R.string.returnButton));
        image.setImageResource(intent.getIntExtra("img",0));
        powrot.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }
}