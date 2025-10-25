package com.example.puppalatedogfood;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import android.widget.AdapterView;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class ViewItems extends AppCompatActivity {

    ListView listView;
    Button btnBack2;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_view_items);

        btnBack2 = findViewById(R.id.btnBack1);
        listView = findViewById(R.id.listView);


        btnBack2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(ViewItems.this,UserDashboardActivity.class);
                startActivity(intent);
            }
        });

        String fruitList[] = {"Dry Food(Kibble)", "Canned Food", "Raw Food", "Prescription Diets", "Special Diets","Home Cooked Food","Gain Free Food"};
        int imageIds[] = {R.drawable.kibble, R.drawable.wetdogfood, R.drawable.rawdogfood, R.drawable.kibble1, R.drawable.dogdiet, R.drawable.homemade, R.drawable.dognutrients};
        String fruitDesc[] = {"Apple Desc", "Orange", "Mango", "Grapes", "Banana"};

        CustomerAdapter adapter = new CustomerAdapter(this, fruitList, imageIds);
        listView.setAdapter(adapter);

        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {

            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                String selectedItem = fruitList[position];

                if ("Apple".equals(selectedItem)) {
                    Intent intent = new Intent(ViewItems.this, Register.class);
                    startActivity(intent);
                }
            }
        });
    }
}






