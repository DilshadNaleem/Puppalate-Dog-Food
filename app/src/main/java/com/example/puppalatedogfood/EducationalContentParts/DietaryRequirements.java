package com.example.puppalatedogfood.EducationalContentParts;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.puppalatedogfood.R;

import java.util.ArrayList;
import java.util.List;

public class DietaryRequirements extends AppCompatActivity {

    private ListView listViewDietaryRequirements;
    private List<DietaryRequirement> dietaryRequirementList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_dietary_requirements);

        listViewDietaryRequirements = findViewById(R.id.listViewDietaryRequirements);

        // Create a list of dietary requirements
        dietaryRequirementList = new ArrayList<>();
        dietaryRequirementList.add(new DietaryRequirement("Puppies", "High protein and fat for growth and development."));
        dietaryRequirementList.add(new DietaryRequirement("Adult Dogs", "Balanced diet with appropriate protein, fat, and fiber for maintenance."));
        dietaryRequirementList.add(new DietaryRequirement("Senior Dogs", "Lower calorie, higher fiber, and joint-supporting nutrients."));
        dietaryRequirementList.add(new DietaryRequirement("Active Dogs", "Higher calorie and protein to support increased energy expenditure."));
        dietaryRequirementList.add(new DietaryRequirement("Dogs with Allergies", "Limited ingredient diet with hypoallergenic components."));

        // Create and set the adapter
        DietaryRequirementAdapter adapter = new DietaryRequirementAdapter(dietaryRequirementList);
        listViewDietaryRequirements.setAdapter(adapter);
    }

    // Custom adapter for ListView
    private class DietaryRequirementAdapter extends ArrayAdapter<DietaryRequirement> {
        public DietaryRequirementAdapter(List<DietaryRequirement> requirements) {
            super(DietaryRequirements.this, 0, requirements);
        }

        @Override
        public View getView(int position, View convertView, ViewGroup parent) {
            if (convertView == null) {
                convertView = LayoutInflater.from(getContext()).inflate(R.layout.list_item_dietary_requirement, parent, false);
            }

            DietaryRequirement requirement = getItem(position);

            TextView requirementName = convertView.findViewById(R.id.textViewRequirementName);
            TextView requirementDescription = convertView.findViewById(R.id.textViewRequirementDescription);

            requirementName.setText(requirement.getName());
            requirementDescription.setText(requirement.getDescription());

            return convertView;
        }
    }
}

