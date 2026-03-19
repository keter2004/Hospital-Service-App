package com.example.hospitalserviceapp.activities;

import android.annotation.SuppressLint;
import android.database.Cursor;import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

import com.example.hospitalserviceapp.R;
import com.example.hospitalserviceapp.DBHelper;
import com.example.hospitalserviceapp.RequestModel;

public class AdminActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    DBHelper db;
    List<RequestModel> list;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin);

        recyclerView = findViewById(R.id.recycler);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        db = new DBHelper(this);
        list = new ArrayList<>();

        // Fetch data from DB
        Cursor cursor = db.getReadableDatabase().rawQuery("SELECT * FROM requests", null);
        if (cursor.moveToFirst()) {
            do {
                list.add(new RequestModel(
                        cursor.getString(1), // service_id/name
                        cursor.getString(3), // ward
                        cursor.getString(4)  // bed
                ));
            } while (cursor.moveToNext());
        }
        cursor.close();

        recyclerView.setAdapter(new RequestAdapter(list));
    }
}