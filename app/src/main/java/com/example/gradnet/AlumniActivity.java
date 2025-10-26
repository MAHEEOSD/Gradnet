package com.example.gradnet;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class AlumniActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_alumni);

        EditText alumniId = findViewById(R.id.alumniId);
        EditText alumniBatch = findViewById(R.id.alumniBatch);
        EditText alumniEmail = findViewById(R.id.alumniEmail);
        EditText alumniPassword = findViewById(R.id.alumniPassword);
        Button loginButton = findViewById(R.id.loginButton);
        Button signupButton = findViewById(R.id.signupButton);

        loginButton.setOnClickListener(v -> {
            // TODO: Add login logic later
        });

        signupButton.setOnClickListener(v -> {
            // TODO: Navigate to signup page if needed
        });
    }
}
