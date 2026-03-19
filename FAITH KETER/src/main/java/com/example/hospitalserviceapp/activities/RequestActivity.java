package com.example.hospitalserviceapp.activities;

import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import com.example.hospitalserviceapp.R;
import com.example.hospitalserviceapp.database.DBHelper.DBHelper;

public class RequestActivity extends AppCompatActivity {

    Spinner serviceSpinner;
    EditText notes, ward, bed;
    Button submit;
    DBHelper db;

    String[] services = {"CL001", "EP002", "LC001", "PS001"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_request);

        serviceSpinner = findViewById(R.id.serviceSpinner);
        notes = findViewById(R.id.notes);
        ward = findViewById(R.id.ward);
        bed = findViewById(R.id.bed);
        submit = findViewById(R.id.submitBtn);

        db = new DBHelper(this);

        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, services);
        serviceSpinner.setAdapter(adapter);

        submit.setOnClickListener(v -> {
            if(ward.getText().toString().isEmpty()){
                ward.setError("Required"); return;
            }
            if(bed.getText().toString().isEmpty()){
                bed.setError("Required"); return;
            }

            db.Request(
                    serviceSpinner.getSelectedItem().toString(),
                    notes.getText().toString(),
                    ward.getText().toString(),
                    bed.getText().toString());

            Toast.makeText(this, "Request Submitted", Toast.LENGTH_SHORT).show();
            finish();
        });
    }
}

