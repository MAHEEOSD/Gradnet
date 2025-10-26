package com.example.gradnet;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class StudentLoginActivity extends AppCompatActivity {

    private EditText studentName, studentId, studentBatch, studentEmail, studentPassword;
    private Button loginButton, signupButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_student_login);

        // Link UI elements
        studentName = findViewById(R.id.studentName);
        studentId = findViewById(R.id.studentId);
        studentBatch = findViewById(R.id.studentBatch);
        studentEmail = findViewById(R.id.studentEmail);
        studentPassword = findViewById(R.id.studentPassword);
        loginButton = findViewById(R.id.loginButton);
        signupButton = findViewById(R.id.signupButton);

        loginButton.setOnClickListener(v -> {
            String name = studentName.getText().toString().trim();
            String id = studentId.getText().toString().trim();
            String batch = studentBatch.getText().toString().trim();
            String email = studentEmail.getText().toString().trim();
            String password = studentPassword.getText().toString().trim();

            if (name.isEmpty() || id.isEmpty() || batch.isEmpty() || email.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
                return;
            }

            // TODO: Replace this placeholder with real authentication logic
            Toast.makeText(this, "Login successful (placeholder)", Toast.LENGTH_SHORT).show();
        });

        signupButton.setOnClickListener(v -> {
            // If you have a SignUpActivity, uncomment the next two lines:
            // Intent intent = new Intent(StudentLoginActivity.this, SignUpActivity.class);
            // startActivity(intent);

            Toast.makeText(this, "Sign Up clicked", Toast.LENGTH_SHORT).show();
        });
    }
}
