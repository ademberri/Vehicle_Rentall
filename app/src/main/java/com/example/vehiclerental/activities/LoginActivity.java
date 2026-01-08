package com.example.vehiclerental.activities;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.vehiclerental.R;

public class LoginActivity extends AppCompatActivity {

    private EditText etUsername;
    private EditText etPassword;
    private Button btnLogin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        //Connect this Java file to the XML layout
        setContentView(R.layout.activity_login);

        //Link the variables to the actual XML items
        etUsername = findViewById(R.id.etUsername);
        etPassword = findViewById(R.id.etPassword);
        btnLogin = findViewById(R.id.btnLogin);

        //Set up the Click Listener
        btnLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                performLogin();
            }
        });
    }

    // A placeholder function for now
    private void performLogin() {

        String username = etUsername.getText().toString().trim();
        String password = etPassword.getText().toString().trim();


        if (username.isEmpty() || password.isEmpty()) {
            Toast.makeText(this, "Please enter username and password", Toast.LENGTH_SHORT).show();
            return;
        }


        if (username.equals("admin") && password.equals("1234")) {


            Intent intent = new Intent(this, AdminDashboardActivity.class);
            startActivity(intent);
            finish(); // Closes LoginActivity so you can't go back by pressing 'Back'
        }

        else if (username.equals("user") && password.equals("1234")) {
            Intent intent = new Intent(this, UserDashboardActivity.class);
            startActivity(intent);
            finish();
        }

        else {
            Toast.makeText(this, "Invalid Username or Password", Toast.LENGTH_SHORT).show();
        }
    }
}