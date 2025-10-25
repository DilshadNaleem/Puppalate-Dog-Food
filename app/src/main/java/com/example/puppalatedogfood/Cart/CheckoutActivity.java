package com.example.puppalatedogfood.Cart;

import android.content.Intent;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import android.view.View;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import com.example.puppalatedogfood.R;

public class CheckoutActivity extends AppCompatActivity {

    private RadioGroup rgPaymentOptions;
    private RadioButton rbCash, rbCredit, rbDebit;
    private Button btnConfirmPayment,btnshopping;
    private TextView tvTotalPriceCheckout;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_checkout);

        rgPaymentOptions = findViewById(R.id.rg_payment_options);
        rbCash = findViewById(R.id.rb_cash);
        rbCredit = findViewById(R.id.rb_credit);
        rbDebit = findViewById(R.id.rb_debit);
        btnConfirmPayment = findViewById(R.id.btn_confirm_payment);
        btnshopping = findViewById(R.id.btnshopping);

        btnshopping.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(CheckoutActivity.this,CartMainActivity.class);
                startActivity(intent);
            }
        });


        // Set the total price from intent or calculate from cart items
        // Example: tvTotalPriceCheckout.setText("Total: $" + totalPrice);

        btnConfirmPayment.setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View v) {
                int selectedId = rgPaymentOptions.getCheckedRadioButtonId();

                if (selectedId == -1) {
                    Toast.makeText(CheckoutActivity.this, "Please select a payment option", Toast.LENGTH_SHORT).show();
                } else {
                    RadioButton selectedRadioButton = findViewById(selectedId);
                    String paymentMethod = selectedRadioButton.getText().toString();

                    // Handle the payment logic here
                    switch (paymentMethod) {
                        case "Cash":
                            processCashPayment();
                            break;
                        case "Credit":
                            processCreditPayment();
                            break;
                        case "Debit":
                            processDebitPayment();
                            break;
                    }
                }
            }
        });
    }

    private void processCashPayment() {
        // Implement cash payment logic
        Toast.makeText(this, "Cash payment selected", Toast.LENGTH_SHORT).show();
        // Redirect or complete the order
    }

    private void processCreditPayment() {
        // Implement credit payment logic
        Toast.makeText(this, "Credit payment selected", Toast.LENGTH_SHORT).show();
        // Redirect or complete the order
    }

    private void processDebitPayment() {
        // Implement debit payment logic
        Toast.makeText(this, "Debit payment selected", Toast.LENGTH_SHORT).show();
        // Redirect or complete the order
    }
}
