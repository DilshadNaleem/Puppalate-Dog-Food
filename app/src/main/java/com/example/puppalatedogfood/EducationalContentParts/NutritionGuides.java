package com.example.puppalatedogfood.EducationalContentParts;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.puppalatedogfood.R;

import java.util.ArrayList;
import java.util.List;

public class NutritionGuides extends AppCompatActivity {

    private ListView listViewNutritionGuides;
    private List<NutritionGuide> nutritionGuideList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_nutrition_guides);

        listViewNutritionGuides = findViewById(R.id.listViewNutritionGuides);

        // Create a list of nutrition guides
        nutritionGuideList = new ArrayList<>();
        nutritionGuideList.add(new NutritionGuide("Essential Nutrients", "Learn about the essential nutrients that dogs need for a balanced diet."));
        nutritionGuideList.add(new NutritionGuide("Choosing the Right Dog Food", "Guidelines on selecting the best dog food for different life stages and needs."));
        nutritionGuideList.add(new NutritionGuide("Homemade Dog Food Recipes", "Explore nutritious and healthy homemade dog food recipes."));
        nutritionGuideList.add(new NutritionGuide("Understanding Dog Food Labels", "How to read and understand dog food labels to make informed choices."));
        nutritionGuideList.add(new NutritionGuide("Supplements for Dogs", "Information on the types of supplements that can benefit your dog's health."));

        // Create and set the adapter
        NutritionGuideAdapter adapter = new NutritionGuideAdapter(nutritionGuideList);
        listViewNutritionGuides.setAdapter(adapter);
    }

    // Custom adapter for ListView
    private class NutritionGuideAdapter extends ArrayAdapter<NutritionGuide> {
        public NutritionGuideAdapter(List<NutritionGuide> guides) {
            super(NutritionGuides.this, 0, guides);
        }

        @Override
        public View getView(int position, View convertView, ViewGroup parent) {
            if (convertView == null) {
                convertView = LayoutInflater.from(getContext()).inflate(R.layout.list_item_nutrition_guide, parent, false);
            }

            NutritionGuide guide = getItem(position);

            TextView guideTitle = convertView.findViewById(R.id.textViewGuideTitle);
            TextView guideDescription = convertView.findViewById(R.id.textViewGuideDescription);

            guideTitle.setText(guide.getTitle());
            guideDescription.setText(guide.getDescription());

            return convertView;
        }
    }
}
