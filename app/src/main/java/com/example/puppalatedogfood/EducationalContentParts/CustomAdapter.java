package com.example.puppalatedogfood.EducationalContentParts;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import com.example.puppalatedogfood.R;

public class CustomAdapter extends ArrayAdapter<String> {
    private final Context context1;
    private final String[] dogList;
    private final int[] imageId;

    public CustomAdapter(Context context1, String[] dogList, int[] imageId) {
        super(context1, R.layout.petlistitem, dogList);
        this.context1 = context1;
        this.dogList = dogList;
        this.imageId = imageId;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        ViewHolder viewHolder;

        if (convertView == null) {
            LayoutInflater inflater = (LayoutInflater) context1.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
            convertView = inflater.inflate(R.layout.petlistitem, parent, false);

            viewHolder = new ViewHolder();
            viewHolder.textView = convertView.findViewById(R.id.textView2);
            viewHolder.imageView = convertView.findViewById(R.id.imageView1);

            convertView.setTag(viewHolder);
        } else {
            viewHolder = (ViewHolder) convertView.getTag();
        }

        viewHolder.textView.setText(dogList[position]);
        viewHolder.imageView.setImageResource(imageId[position]);

        // Set OnClickListener for the image
        viewHolder.imageView.setOnClickListener(v -> {
            if (dogList[position].equals("Articles")) {
                Intent intent = new Intent(context1, activity_article.class);
                context1.startActivity(intent);
            }
            else if (dogList[position].equals("Videos")) {
                Intent intent = new Intent(context1,Videos.class);
                context1.startActivity(intent);
            }
            else if (dogList[position].equals("Guides about dog Nutrients")) {
                Intent intent = new Intent(context1,NutritionGuides.class);
                context1.startActivity(intent);
            }
            else if (dogList[position].equals("Different dog breeds")) {
                Intent intent = new Intent(context1, DogBreeds.class);
                context1.startActivity(intent);
            }
            else if (dogList[position].equals("Life Stages")) {
                Intent intent = new Intent(context1,Life_Stages.class);
                context1.startActivity(intent);
            }
            else if (dogList[position].equals("Dietary Requirements")) {
                Intent intent = new Intent(context1,DietaryRequirements.class);
                context1.startActivity(intent);
            }
            else if (dogList[position].equals("Health Tips")) {
                Intent intent = new Intent(context1,HealthTips.class);
                context1.startActivity(intent);
            }

        });

        return convertView;
    }

    static class ViewHolder {
        TextView textView;
        ImageView imageView;
    }
}
