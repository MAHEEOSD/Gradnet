package com.example.gradnet;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        Button studentButton = findViewById(R.id.studentButton);
        Button alumniButton = findViewById(R.id.alumniButton);

        studentButton.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, StudentLoginActivity.class);
            startActivity(intent);
        });

        alumniButton.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, AlumniActivity.class);
            startActivity(intent);
        });
    }
}
