
package com.example.hospitalserviceapp.activities;

import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import com.example.hospitalserviceapp.R;

import database.DBHelper;

public class SignUpActivity extends AppCompatActivity {

    EditText email, password;
    Button register;
    DBHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_signup);

        email = findViewById(R.id.email);
        password = findViewById(R.id.password);
        register = findViewById(R.id.registerBtn);

        db = new DBHelper(this);

        register.setOnClickListener(v -> {
            if(db.registerUser(email.getText().toString(), password.getText().toString())){
                Toast.makeText(this, "Registered Successfully", Toast.LENGTH_SHORT).show();
                finish();
            }
        });
    }
}
