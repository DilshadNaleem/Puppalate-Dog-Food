package com.example.puppalatedogfood;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.puppalatedogfood.Admin.Add_Item;
import com.example.puppalatedogfood.UserPackage.Search_Items;
import com.example.puppalatedogfood.UserPackage.Search_users;

public class AdminDashboardActivity extends AppCompatActivity {

    Button btnadditem, btnsearchitem,btnsearchstaff, btnlogout;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_admin_dashboard);

       btnadditem = findViewById(R.id.ivadditem);
       btnsearchitem = findViewById(R.id.btnSearchItem);
       btnsearchstaff = findViewById(R.id.btnSearchStaff);
       btnlogout = findViewById(R.id.ivLogout);

        btnadditem.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(AdminDashboardActivity.this, Add_Item.class);
                startActivity(intent);
                Toast.makeText(AdminDashboardActivity.this, "Add Item Clicked", Toast.LENGTH_SHORT).show();
            }
        });

        btnsearchstaff.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent intent = new Intent(AdminDashboardActivity.this, Search_users.class);
                startActivity(intent);
                Toast.makeText(AdminDashboardActivity.this, "Search Staff Clicked", Toast.LENGTH_SHORT).show();
            }
        });

        btnsearchitem.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(AdminDashboardActivity.this, Search_Items.class);
                startActivity(intent);
                Toast.makeText(AdminDashboardActivity.this, "Search Items Clicked", Toast.LENGTH_SHORT).show();
            }
        });

        btnlogout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(AdminDashboardActivity.this,Login.class);
                startActivity(intent);
                Toast.makeText(AdminDashboardActivity.this, "Thank you Admin", Toast.LENGTH_SHORT).show();
            }
        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}