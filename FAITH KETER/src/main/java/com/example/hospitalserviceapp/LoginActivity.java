package com.example.hospitalserviceapp; // Check if this matches your folder structure

import android.content.Intent;
import android.os.Bundle;import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

// Import your DBHelper (Adjust this if your DBHelper is in a .database subfolder)
import com.example.hospitalserviceapp.activities.MainActivity;
import com.example.hospitalserviceapp.activities.SignUpActivity;
import com.example.hospitalserviceapp.database.DBHelper.DBHelper;

public class LoginActivity extends AppCompatActivity {

    EditText email, password;
    Button login;
    TextView register;
    DBHelper db; // Declare it once here

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Ensure your XML file in res/layout is actually named "login.xml"
        // If it is named "activity_login.xml", change this to R.layout.activity_login
        setContentView(R.layout.activity_login);

        // Initialize Database
        db = new DBHelper(this);

        // Initialize UI Elements
        email = findViewById(R.id.email);
        password = findViewById(R.id.password);
        login = findViewById(R.id.loginBtn);
        register = findViewById(R.id.registerLink);

        // Login Button Logic
        login.setOnClickListener(v -> {
            String userEmail = email.getText().toString().trim();
            String userPass = password.getText().toString().trim();

            if (userEmail.isEmpty() || userPass.isEmpty()) {
                Toast.makeText(this, "Please enter all fields", Toast.LENGTH_SHORT).show();
            } else {
                if(db.checkUser(userEmail, userPass)){
                    Toast.makeText(this, "Login Successful", Toast.LENGTH_SHORT).show();
                    // FIXED: Changed MainAtivity to MainActivity
                    Intent intent = new Intent(LoginActivity.this, MainActivity.class);
                    startActivity(intent);
                    finish(); // Closes Login so user can't go back to it with back button
                } else {
                    Toast.makeText(this, "Invalid Email or Password", Toast.LENGTH_SHORT).show();
                }
            }
        });

        // Register Link Logic
        register.setOnClickListener(v -> {
            // Ensure you actually have a class named SignUpActivity or SignUp
            Intent intent = new Intent(LoginActivity.this, SignUpActivity.class);
            startActivity(intent);
        });
    }
}