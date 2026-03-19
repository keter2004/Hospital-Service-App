package com.example.hospitalserviceapp.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import com.example.hospitalserviceapp.R;

public class MainActivity extends AppCompatActivity {

    Button addRequest;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        addRequest = findViewById(R.id.addRequestBtn);

        addRequest.setOnClickListener(v -> startActivity(new Intent(this, RequestActivity.class)));
    }
}


