package com.example.puppalatedogfood;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;
import android.widget.ImageView;

public class CustomerAdapter extends ArrayAdapter<String> {
    private final Context context;
    private final String[] fruitList;
    private final int[] imageIds;

    public CustomerAdapter(Context context, String[] fruitList, int[] imageIds) {
        super(context,R.layout.activity_listitem,fruitList);
        this.context = context;
        this.fruitList = fruitList;
        this.imageIds = imageIds;
    }

    public View getView(int position, View convertView, ViewGroup parent) {
        LayoutInflater inflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
        View rowView = inflater.inflate(R.layout.activity_listitem,parent,false);

        TextView textView  = rowView.findViewById(R.id.textView);
        ImageView imageView = rowView.findViewById(R.id.imageView);

        textView.setText(fruitList[position]);
        imageView.setImageResource(imageIds[position]);

        return  rowView;
    }
}




