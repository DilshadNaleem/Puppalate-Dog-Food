package com.example.puppalatedogfood;

import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class Login extends AppCompatActivity {
    EditText etPassword;
    EditText etUsername;
    TextView txtError;
    TextView txtregister;
    Button btnLogin;
    DataBaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        dbHelper = new DataBaseHelper(this);

        etPassword = findViewById(R.id.etPasswordLogin);
        etUsername = findViewById(R.id.etEmailAddress);
        btnLogin = findViewById(R.id.btnLogin);
        txtregister = findViewById(R.id.txtRegisterIntent);
        txtError = findViewById(R.id.txtError);

        txtregister.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Login.this, Register.class);
                startActivity(intent);
            }
        });

        btnLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String username = etUsername.getText().toString();
                String password = etPassword.getText().toString();

                if (username.isEmpty() || password.isEmpty()) {
                    txtError.setText("Please fill in all fields");
                } else if (checkUserCredentials(username, password)) {
                    String userType = getUserType(username);

                    if (userType != null) {
                        if (userType.equals("Admin")) {
                            Intent intent = new Intent(Login.this, AdminDashboardActivity.class);
                            startActivity(intent);
                        } else {
                            Intent intent = new Intent(Login.this, UserDashboardActivity.class);
                            startActivity(intent);
                        }

                        finish();
                    } else {
                        txtError.setText("Login Failed! Invalid User Type.");
                    }
                } else {
                    txtError.setText("Login Failed! Invalid Credentials.");
                }
            }
        });
    }

    private boolean checkUserCredentials(String username, String password) {
        SQLiteDatabase db = dbHelper.openDB();
        String selection = "email = ? AND password = ?";
        String[] selectionArgs = {username, password};

        Cursor cursor = db.query("users", null, selection, selectionArgs, null, null, null);
        boolean credentialsMatch = cursor.getCount() > 0;
        cursor.close();
        db.close();
        return credentialsMatch;
    }

    private String getUserType(String email) {
        SQLiteDatabase db = dbHelper.openDB();
        String selection = "email = ?";
        String[] selectionArgs = {email};

        Cursor cursor = db.query("users", new String[]{"usertype"}, selection, selectionArgs, null, null, null);
        if (cursor.moveToFirst()) {
            String userType = cursor.getString(cursor.getColumnIndexOrThrow("usertype"));
            cursor.close();
            db.close();
            return userType;
        } else {
            cursor.close();
            db.close();
            return null;
        }
    }
}
