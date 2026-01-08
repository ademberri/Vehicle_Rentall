package com.example.vehiclerental.activities;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import com.example.vehiclerental.R;
import com.example.vehiclerental.models.Vehicle;
import com.example.vehiclerental.utils.DataStorage;
import java.util.ArrayList;

public class AddEditVehicleActivity extends AppCompatActivity {

    private EditText etName;
    private EditText etPrice;
    private ImageView ivImage;
    private Button btnSave, btnSelectImage;


    private String selectedImageUriString = "no_image";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_edit_vehicle);

        etName = findViewById(R.id.etVehicleName);
        etPrice = findViewById(R.id.etVehiclePrice);
        ivImage = findViewById(R.id.ivVehicleImage);
        btnSelectImage = findViewById(R.id.btnSelectImage);
        btnSave = findViewById(R.id.btnSaveVehicle);

        // Setup the Image Picker
        ActivityResultLauncher<Intent> imagePickerLauncher = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(),
                result -> {
                    if (result.getResultCode() == RESULT_OK && result.getData() != null) {
                        Uri uri = result.getData().getData();

                        //Give the app permission to read this file permanently
                        try {
                            getContentResolver().takePersistableUriPermission(uri, Intent.FLAG_GRANT_READ_URI_PERMISSION);
                        } catch (Exception e) {
                            e.printStackTrace();
                        }

                        ivImage.setImageURI(uri);

                        selectedImageUriString = uri.toString();
                    }
                }
        );

        //Button Click to Open Gallery
        btnSelectImage.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_OPEN_DOCUMENT);
            intent.addCategory(Intent.CATEGORY_OPENABLE);
            intent.setType("image/*");
            imagePickerLauncher.launch(intent);
        });

        btnSave.setOnClickListener(v -> saveVehicle());
    }

    private void saveVehicle() {
        String name = etName.getText().toString().trim();
        String priceString = etPrice.getText().toString().trim();

        if (name.isEmpty() || priceString.isEmpty()) {
            Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        double price = Double.parseDouble(priceString);

        ArrayList<Vehicle> currentList = DataStorage.loadVehicles(this);
        if (currentList == null) currentList = new ArrayList<>();

        int id = (int) System.currentTimeMillis();

        Vehicle newCar = new Vehicle(id, name, price, selectedImageUriString);

        currentList.add(newCar);
        DataStorage.saveVehicles(this, currentList);

        Toast.makeText(this, "Vehicle Saved!", Toast.LENGTH_SHORT).show();
        finish();
    }
}