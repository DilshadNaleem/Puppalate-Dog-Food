package com.example.puppalatedogfood;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.drawerlayout.widget.DrawerLayout;

import com.example.puppalatedogfood.Cart.CartMainActivity;
import com.example.puppalatedogfood.Cart.UpdateOrder;
import com.example.puppalatedogfood.EducationalContentParts.EducationalContent;
import com.example.puppalatedogfood.UserPackage.Account;
import com.example.puppalatedogfood.UserPackage.Search_Items;
import com.example.puppalatedogfood.UserPackage.User;
import com.example.puppalatedogfood.ui.theme.AboutUS;
import com.google.android.material.navigation.NavigationView;

public class UserDashboardActivity extends AppCompatActivity {

    private DataBaseHelper dbHelper;
    private TextView textUsername;
    private TextView textUserEmail;
    private String loggedInUserEmail;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_user_dashboard);

        // Initialize database helper
        dbHelper = new DataBaseHelper(this);

        // Retrieve logged-in user's email from intent extras
        Intent intent = getIntent();
        loggedInUserEmail = intent.getStringExtra("USER_EMAIL");

        // Check if the email is null or empty
        if (loggedInUserEmail == null || loggedInUserEmail.isEmpty()) {
            // Handle the case where the email is not provided
            loggedInUserEmail = "dilshad13@gmail.com"; // Or handle it as needed
        }

        DrawerLayout drawerLayout = findViewById(R.id.drawerLayout);
        ImageButton buttonDrawerToggle = findViewById(R.id.buttonDrawertoggle);
        NavigationView navigationView = findViewById(R.id.navigationview);

        buttonDrawerToggle.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                drawerLayout.open();
            }
        });

        // Retrieve and set user details in the drawer header
        View headerView = navigationView.getHeaderView(0);
        ImageView userImage = headerView.findViewById(R.id.userImage);
        textUsername = headerView.findViewById(R.id.testUsername);
        textUserEmail = headerView.findViewById(R.id.txtEmail);

        // Fetch user details
        User user = dbHelper.getUserByEmail(loggedInUserEmail);
        if (user != null) {
            textUsername.setText(user.getFirstName() + " " + user.getLastName());
            textUserEmail.setText(user.getEmail());
        } else {
            textUsername.setText("User Not Found");
            textUserEmail.setText("No Email");
        }

        userImage.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(UserDashboardActivity.this, textUsername.getText(), Toast.LENGTH_SHORT).show();
            }
        });

        navigationView.setNavigationItemSelectedListener(new NavigationView.OnNavigationItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                int itemId = item.getItemId();

                if (itemId == R.id.navAccount) {
                    startActivity(new Intent(UserDashboardActivity.this, Account.class));
                    Toast.makeText(UserDashboardActivity.this, "Account Clicked", Toast.LENGTH_SHORT).show();
                } else if (itemId == R.id.navLogout) {
                    startActivity(new Intent(UserDashboardActivity.this, Register.class));
                    Toast.makeText(UserDashboardActivity.this, "Logout Clicked", Toast.LENGTH_SHORT).show();
                } else if (itemId == R.id.navContent) {
                    startActivity(new Intent(UserDashboardActivity.this, EducationalContent.class));
                    Toast.makeText(UserDashboardActivity.this, "Educational Content Clicked", Toast.LENGTH_SHORT).show();
                } else if (itemId == R.id.navCategory) {
                    startActivity(new Intent(UserDashboardActivity.this, ViewItems.class));
                    Toast.makeText(UserDashboardActivity.this, "Category Clicked", Toast.LENGTH_SHORT).show();
                } else if (itemId == R.id.navCart) {
                    startActivity(new Intent(UserDashboardActivity.this, CartMainActivity.class));
                    Toast.makeText(UserDashboardActivity.this, "Cart Clicked", Toast.LENGTH_SHORT).show();
                } else if (itemId == R.id.navManageCart) {
                    startActivity(new Intent(UserDashboardActivity.this, UpdateOrder.class));
                    Toast.makeText(UserDashboardActivity.this, "Manage Orders Clicked",Toast.LENGTH_SHORT).show();
                } else if (itemId == R.id.navTerms) {
                    startActivity(new Intent(UserDashboardActivity.this, TermsAndConditions.class));
                    Toast.makeText(UserDashboardActivity.this, "Terms and Conditions Clicked", Toast.LENGTH_SHORT).show();
                } else if (itemId == R.id.navContact) {
                    startActivity(new Intent(UserDashboardActivity.this, AboutUS.class));
                    Toast.makeText(UserDashboardActivity.this, "Contact Clicked", Toast.LENGTH_SHORT).show();
                } else if (itemId == R.id.navShare) {
                    Toast.makeText(UserDashboardActivity.this, "Share Clicked", Toast.LENGTH_SHORT).show();
                } else if (itemId == R.id.navSearch) {
                    startActivity(new Intent(UserDashboardActivity.this, Search_Items.class));
                    Toast.makeText(UserDashboardActivity.this, "Search Clicked", Toast.LENGTH_SHORT).show();
                }

                drawerLayout.close();
                return true;
            }
        });
    }
}
