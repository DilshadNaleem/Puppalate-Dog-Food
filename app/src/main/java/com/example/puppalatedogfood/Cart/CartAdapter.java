package com.example.puppalatedogfood.Cart;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import com.example.puppalatedogfood.R;

import java.util.List;

public class CartAdapter extends BaseAdapter {
    private List<CartItem> cartItemList;
    private LayoutInflater inflater;
    private OnQuantityChangeListener quantityChangeListener;

    public interface OnQuantityChangeListener {
        void onQuantityChange();
    }

    public CartAdapter(Context context, List<CartItem> cartItemList, OnQuantityChangeListener listener) {
        this.cartItemList = cartItemList;
        this.inflater = LayoutInflater.from(context);
        this.quantityChangeListener = listener;
    }

    @Override
    public int getCount() {
        return cartItemList.size();
    }

    @Override
    public Object getItem(int position) {
        return cartItemList.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = inflater.inflate(R.layout.activity_list_item_cart, parent, false);
        }

        ImageView itemImage = convertView.findViewById(R.id.item_image);
        TextView itemName = convertView.findViewById(R.id.item_name);
        TextView itemPrice = convertView.findViewById(R.id.item_price);
        TextView tvQuantity = convertView.findViewById(R.id.tv_quantity);
        Button btnIncrement = convertView.findViewById(R.id.btn_increment);
        Button btnDecrement = convertView.findViewById(R.id.btn_decrement);

        CartItem item = cartItemList.get(position);

        itemImage.setImageResource(item.getImageResource());
        itemName.setText(item.getName());
        itemPrice.setText("Price: Rs." + String.format("%.2f", item.getPrice()));
        tvQuantity.setText(String.valueOf(item.getQuantity()));

        btnIncrement.setOnClickListener(v -> {
            item.incrementQuantity();
            tvQuantity.setText(String.valueOf(item.getQuantity()));
            notifyDataSetChanged();
            if (quantityChangeListener != null) {
                quantityChangeListener.onQuantityChange(); // Notify listener
            }
        });

        btnDecrement.setOnClickListener(v -> {
            if (item.getQuantity() > 0) {
                item.decrementQuantity();
                tvQuantity.setText(String.valueOf(item.getQuantity()));
                notifyDataSetChanged();
                if (quantityChangeListener != null) {
                    quantityChangeListener.onQuantityChange(); // Notify listener
                }
            }
        });

        return convertView;
    }
}
