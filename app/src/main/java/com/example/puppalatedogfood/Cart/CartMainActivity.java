package com.example.puppalatedogfood.Cart;

import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.puppalatedogfood.DataBaseHelper;
import com.example.puppalatedogfood.R;
import com.example.puppalatedogfood.UserDashboardActivity;
import com.example.puppalatedogfood.UserPackage.User;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class CartMainActivity extends AppCompatActivity implements CartAdapter.OnQuantityChangeListener {

    private ListView listViewCart;
    private TextView tvTotalPrice;
    private CartAdapter adapter;
    private List<CartItem> cartItemList;
    private Button btnCheckout;
    private DataBaseHelper dbHelper;
    private User currentUser;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cart_main);

        dbHelper = new DataBaseHelper(this);

        currentUser = getCurrentUser();

        listViewCart = findViewById(R.id.list_view_cart);
        tvTotalPrice = findViewById(R.id.tv_total_price);
        Button btnAddToCart = findViewById(R.id.btn_add_to_cart);
        btnCheckout = findViewById(R.id.btncheckout);

        btnCheckout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                handleCheckout();

                Intent intent = new Intent(CartMainActivity.this, CheckoutActivity.class);
                startActivity(intent);
            }
        });

        btnAddToCart.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent intent = new Intent(CartMainActivity.this, UserDashboardActivity.class);
                startActivity(intent);
            }
        });

        cartItemList = new ArrayList<>();
        adapter = new CartAdapter(this, cartItemList, this);
        listViewCart.setAdapter(adapter);

        loadCartItems();
    }

    private void loadCartItems() {
        cartItemList.clear();
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = db.query("item", null, null, null, null, null, null);

        if (cursor != null && cursor.moveToFirst()) {
            do {
                String itemName = cursor.getString(cursor.getColumnIndexOrThrow("itemname"));
                double itemPrice = cursor.getDouble(cursor.getColumnIndexOrThrow("itemprice"));
                int itemQuantity = cursor.getInt(cursor.getColumnIndexOrThrow("quantity"));

                CartItem cartItem = new CartItem(itemName, itemPrice, R.drawable.logo);
                cartItem.setQuantity(itemQuantity);
                cartItemList.add(cartItem);
            } while (cursor.moveToNext());
            cursor.close();
        }

        adapter.notifyDataSetChanged();
        updateTotalPrice();
    }

    @Override
    public void onQuantityChange() {
        updateTotalPrice();
    }

    private void updateTotalPrice() {
        double totalPrice = 0.0;
        for (CartItem item : cartItemList) {
            totalPrice += item.getPrice() * item.getQuantity();
        }
        tvTotalPrice.setText("Total Price: Rs." + String.format("%.2f", totalPrice));
    }

    private void handleCheckout() {
        double totalPrice = 0.0;
        for (CartItem item : cartItemList) {
            totalPrice += item.getPrice() * item.getQuantity();
        }
        String formattedTotalPrice = String.format("%.2f", totalPrice);

        String currentDate = getCurrentDate();

        long orderId = dbHelper.insertOrder(currentUser.getUserId(), currentDate, formattedTotalPrice);
        if (orderId != -1) {
            for (CartItem item : cartItemList) {
                dbHelper.insertOrderDetail(
                        (int) orderId,
                        currentUser.getUserId(),
                        currentUser.getFirstName() + " " + currentUser.getLastName(),
                        item.getName(),
                        String.valueOf(item.getPrice()),
                        item.getQuantity(),
                        String.valueOf(item.getPrice() * item.getQuantity())
                );
            }

            Intent intent = new Intent(CartMainActivity.this, UserDashboardActivity.class);
            startActivity(intent);
            finish();
        } else {
            // Handle error
        }
    }

    private String getCurrentDate() {
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
        return dateFormat.format(new Date());
    }

    private User getCurrentUser() {

        return new User(1, "John", "Doe", "john.doe@example.com", "password", "customer", "123 Street", "card");
    }
}
