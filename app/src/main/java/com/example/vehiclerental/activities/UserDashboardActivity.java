package com.example.vehiclerental.activities;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.vehiclerental.R;
import com.example.vehiclerental.adapters.VehicleAdapter;
import com.example.vehiclerental.models.Vehicle;
import com.example.vehiclerental.utils.DataStorage;
import java.util.ArrayList;

public class UserDashboardActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private Button btnLogout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_user_dashboard);

        recyclerView = findViewById(R.id.recyclerViewUser);
        btnLogout = findViewById(R.id.btnLogoutUser);

        // Setup Logout
        btnLogout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(UserDashboardActivity.this, LoginActivity.class);
                startActivity(intent);
                finish();
            }
        });

        // Load the list
        loadVehicles();
    }

    private void loadVehicles() {
        ArrayList<Vehicle> list = DataStorage.loadVehicles(this);
        if (list == null) list = new ArrayList<>();

        VehicleAdapter adapter = new VehicleAdapter(this, list, new VehicleAdapter.OnVehicleClickListener() {
            @Override
            public void onVehicleClick(Vehicle vehicle) {
                // This code runs when a car is clicked

                Intent intent = new Intent(UserDashboardActivity.this, BookingActivity.class);

                //Pass the selected vehicle to the next screen
                intent.putExtra("selected_vehicle", vehicle);

                startActivity(intent);
            }
        });

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);
    }
}