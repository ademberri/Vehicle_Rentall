package com.example.vehiclerental.activities;

import static com.example.vehiclerental.utils.DataStorage.loadVehicles;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.example.vehiclerental.R;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.example.vehiclerental.adapters.VehicleAdapter;
import com.example.vehiclerental.models.Vehicle;
import com.example.vehiclerental.utils.DataStorage;
import java.util.ArrayList;

public class AdminDashboardActivity extends AppCompatActivity {

    private Button btnLogout;



    private Button btnAddVehicle;
    private RecyclerView recyclerView;

    //auto refreshing the screen
    @Override
    protected void onResume() {
        super.onResume();
        loadVehicles();
    }

    private void loadVehicles() {

        ArrayList<Vehicle> list = DataStorage.loadVehicles(this);


        if (list == null) {
            list = new ArrayList<>();
        }


        VehicleAdapter adapter = new VehicleAdapter(this, list, new VehicleAdapter.OnVehicleClickListener() {
            @Override
            public void onVehicleClick(Vehicle vehicle) {
            }
        });
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);
    }


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_dashboard);


        btnLogout = findViewById(R.id.btnLogout);
        btnAddVehicle = findViewById(R.id.btnAddVehicle);
        recyclerView = findViewById(R.id.recyclerViewVehicles);


        btnLogout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(AdminDashboardActivity.this, LoginActivity.class);
                startActivity(intent);
                finish();
            }
        });

        //Setup Add Vehicle Logic
        btnAddVehicle.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(AdminDashboardActivity.this, AddEditVehicleActivity.class);
                startActivity(intent);
            }
        });
    }
}