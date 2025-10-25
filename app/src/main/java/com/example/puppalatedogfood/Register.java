package com.example.puppalatedogfood;

import android.content.ContentValues;
import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import java.util.regex.Pattern;

public class Register extends AppCompatActivity {

    EditText etFirstName, etLastName, etEmail, etPassword, etAddress ,etConfirmPassword, etpayment;
    Button btnRegister;
    TextView txterror;
    TextView btnLogin;
    DataBaseHelper dbHelper;
    Spinner SpinnerUserType;
    String UserType[] = {"Admin", "User"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.register);

        etpayment = findViewById(R.id.etPayment);
        etFirstName = findViewById(R.id.etFirstName);
        etLastName = findViewById(R.id.etLastName);
        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        etConfirmPassword = findViewById(R.id.etConfirmPassword);
        etAddress = findViewById(R.id.etAddress);
        txterror = findViewById(R.id.txterror);
        btnRegister = findViewById(R.id.btnRegister);
        btnLogin = findViewById(R.id.txtloginintent);
        SpinnerUserType = findViewById(R.id.usertype);
        dbHelper = new DataBaseHelper(this);

        // Set up the Spinner with the user types
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, UserType);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        SpinnerUserType.setAdapter(adapter);

        btnLogin.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                Intent intent = new Intent(Register.this, Login.class);
                startActivity(intent);
            }
        });

        btnRegister.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String username = etEmail.getText().toString();
                String password = etPassword.getText().toString();
                String firstname = etFirstName.getText().toString();
                String lastname = etLastName.getText().toString();
                String address = etAddress.getText().toString();
                String email = etEmail.getText().toString();
                String confirmpassword = etConfirmPassword.getText().toString();
                String userType = SpinnerUserType.getSelectedItem().toString();
                String payment = etpayment.getText().toString();

                if (username.isEmpty() || password.isEmpty() || confirmpassword.isEmpty() || firstname.isEmpty() || lastname.isEmpty() || address.isEmpty() || payment.isEmpty()) {
                    txterror.setText("Please fill in all the fields!");
                } else if (!password.equals(confirmpassword)) {
                    txterror.setText("Passwords do not match!");
                } else if (!isValidEmail(email)) {
                    txterror.setText("Invalid email address!");
                } else if (isEmailRegistered(email)) {
                    txterror.setText("Email is already registered!");
                } else {
                    SQLiteDatabase database = dbHelper.getWritableDatabase();

                    ContentValues values = new ContentValues();
                    values.put("firstname", firstname);
                    values.put("lastname", lastname);
                    values.put("email", username);
                    values.put("password", password);
                    values.put("address",address);
                    values.put("payment" , payment);
                    values.put("usertype", userType); // Add user type to database

                    long newRowId = database.insert("users", null, values);

                    if (newRowId != -1) {
                        Toast.makeText(Register.this, "Registration Successful!", Toast.LENGTH_SHORT).show();
                        Intent intent = new Intent(Register.this,Login.class);
                        startActivity(intent);

                        finish();
                    } else {
                        txterror.setText("Registration Failed");
                    }
                }
            }
        });
    }

    private boolean isEmailRegistered(String email) {
        SQLiteDatabase database = dbHelper.getReadableDatabase();
        String selection = "email = ?";
        String[] selectionArgs = {email};
        Cursor cursor = database.query("users", new String[]{"email"}, selection, selectionArgs, null, null, null);
        boolean isRegistered = cursor.getCount() > 0;
        cursor.close();
        database.close();
        return isRegistered;
    }

    private boolean isValidEmail(String email) {
        String emailPattern = "^[a-zA-Z0-9._-]+@[a-z]+\\.+[a-z]+$";
        return Pattern.matches(emailPattern, email);
    }
}
