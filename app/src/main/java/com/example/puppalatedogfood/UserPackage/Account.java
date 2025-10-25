package com.example.puppalatedogfood.UserPackage;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import android.content.Intent;import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import com.example.puppalatedogfood.DataBaseHelper;
import com.example.puppalatedogfood.MainActivity;
import com.example.puppalatedogfood.MainHomeActivity;
import com.example.puppalatedogfood.R;
import com.example.puppalatedogfood.UserDashboardActivity;


public class Account extends AppCompatActivity {
    private EditText etFirstName, etLastName, etEmail, etAddress, etPaymentMethod;
    private Button btnUpdateProfile, btnBack;
    private TextView tvMessage;
    private DataBaseHelper dbHelper;
    private String userEmail;
    private User currentUser;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_edit_profile);

        etFirstName = findViewById(R.id.etFirstName);
        etLastName = findViewById(R.id.etLastName);
        etEmail = findViewById(R.id.etEmail);
        etAddress = findViewById(R.id.etAddress);
        etPaymentMethod = findViewById(R.id.etPaymentMethod);
        btnUpdateProfile = findViewById(R.id.btnUpdateProfile);
        tvMessage = findViewById(R.id.tvMessage);
        btnBack = findViewById(R.id.btnBack);

        dbHelper = new DataBaseHelper(this);

        Intent intent = getIntent();
        userEmail = intent.getStringExtra("USER_EMAIL");

        populateFields();

        btnUpdateProfile.setOnClickListener(v -> updateProfile());

        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Account.this, UserDashboardActivity.class);
                startActivity(intent);
            }
        });
    }

    private void populateFields() {
        currentUser = dbHelper.getUserByEmail(userEmail);
        if (currentUser != null) {
            etFirstName.setText(currentUser.getFirstName());
            etLastName.setText(currentUser.getLastName());
            etEmail.setText(currentUser.getEmail());
            etAddress.setText(currentUser.getAddress());
            etPaymentMethod.setText(currentUser.getPayment());
        }
    }

    private void updateProfile() {
        String firstName = etFirstName.getText().toString();
        String lastName = etLastName.getText().toString();
        String email = etEmail.getText().toString();
        String address = etAddress.getText().toString();
        String paymentMethod = etPaymentMethod.getText().toString();

        if (firstName.isEmpty() || lastName.isEmpty() || email.isEmpty() || address.isEmpty() || paymentMethod.isEmpty()) {
            tvMessage.setText("Please fill in all fields.");
            tvMessage.setVisibility(View.VISIBLE);
        } else {
            ContentValues values = new ContentValues();
            values.put("firstname", firstName);
            values.put("lastname", lastName);
            values.put("email", email);
            values.put("address", address);
            values.put("payment", paymentMethod);

            boolean success = dbHelper.updateUserProfile(email, values);
            if (success) {

                if (currentUser != null) {
                    currentUser.setFirstName(firstName);
                    currentUser.setLastName(lastName);
                    currentUser.setAddress(address);
                    currentUser.setPayment(paymentMethod);
                }

                Toast.makeText(this, "Profile updated successfully!", Toast.LENGTH_SHORT).show();
                finish();
            } else {
                tvMessage.setText("Profile update failed.");
                tvMessage.setVisibility(View.VISIBLE);
            }
        }
    }
}
