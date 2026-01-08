package com.example.vehiclerental.activities;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.vehiclerental.R;
import com.example.vehiclerental.models.Rental;
import com.example.vehiclerental.models.Vehicle;
import com.example.vehiclerental.utils.DataStorage;
import java.util.ArrayList;

public class BookingActivity extends AppCompatActivity {

    private TextView tvTitle;
    private EditText etDays;
    private Button btnConfirm;
    private Vehicle selectedVehicle;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_booking);

        tvTitle = findViewById(R.id.tvBookingTitle);
        etDays = findViewById(R.id.etDays);
        btnConfirm = findViewById(R.id.btnConfirm);

        //Get the Vehicle passed from the previous screen
        selectedVehicle = (Vehicle) getIntent().getSerializableExtra("selected_vehicle");

        if (selectedVehicle != null) {
            tvTitle.setText("Rent: " + selectedVehicle.getName());
        }


        btnConfirm.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                confirmBooking();
            }
        });
    }

    private void confirmBooking() {
        String daysStr = etDays.getText().toString().trim();
        if (daysStr.isEmpty()) {
            Toast.makeText(this, "Enter number of days", Toast.LENGTH_SHORT).show();
            return;
        }

        int days = Integer.parseInt(daysStr);
        double totalCost = days * selectedVehicle.getPrice();

        //Create a Rental Object
        Rental newRental = new Rental(
                (int) System.currentTimeMillis(),
                selectedVehicle.getId(),
                selectedVehicle.getName(),
                "User",
                totalCost,
                days
        );


        ArrayList<Rental> rentalList = DataStorage.loadRentals(this);
        if (rentalList == null) rentalList = new ArrayList<>();

        rentalList.add(newRental);
        DataStorage.saveRentals(this, rentalList);

        Toast.makeText(this, "Booked for $" + totalCost, Toast.LENGTH_LONG).show();
        finish();
    }
}