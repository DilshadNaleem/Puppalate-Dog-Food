package com.example.puppalatedogfood.Cart;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.puppalatedogfood.R;
import com.example.puppalatedogfood.Register;

public class UpdateOrder extends AppCompatActivity {

    private TextView tvOrderDetails;
    private Button btnUpdateOrder, btnCancelOrder;
    private OrderItem orderItem;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_update_order);

        tvOrderDetails = findViewById(R.id.tv_order_details);
        btnUpdateOrder = findViewById(R.id.btn_update_order);
        btnCancelOrder = findViewById(R.id.btn_cancel_order);

        Intent intent = getIntent();
        if (intent != null && intent.hasExtra("orderItem")) {
            orderItem = (OrderItem) intent.getSerializableExtra("orderItem");
            tvOrderDetails.setText("Order: " + orderItem.getOrderName() + "\nStatus: " + orderItem.getOrderStatus());
        }

        btnUpdateOrder.setOnClickListener(v -> {
            // Update order logic here

            // For now, just return to CartMainActivity
            Intent updateIntent = new Intent(UpdateOrder.this, CartMainActivity.class);
            startActivity(updateIntent);
            finish();
        });

        btnCancelOrder.setOnClickListener(v -> {
            // Cancel order logic here

            // For now, just return to CartMainActivity
            Toast.makeText(UpdateOrder.this, "Cacnel Successful!", Toast.LENGTH_SHORT).show();
            finish();
        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}