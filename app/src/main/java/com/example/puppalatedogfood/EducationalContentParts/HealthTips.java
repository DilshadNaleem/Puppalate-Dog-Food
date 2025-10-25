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

import com.example.puppalatedogfood.R;

import java.util.ArrayList;
import java.util.List;

public class HealthTips extends AppCompatActivity {

    private ListView listViewHealthTips;
    private List<HealthTip> healthTipList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_health_tips);

        listViewHealthTips = findViewById(R.id.listViewHealthTips);

        // Create a list of health tips
        healthTipList = new ArrayList<>();
        healthTipList.add(new HealthTip("Regular Exercise", "Ensure your dog gets regular exercise to maintain a healthy weight and fitness."));
        healthTipList.add(new HealthTip("Balanced Diet", "Provide a balanced diet appropriate for your dog’s age, size, and health condition."));
        healthTipList.add(new HealthTip("Routine Vet Checkups", "Schedule regular vet checkups to monitor and maintain your dog's overall health."));
        healthTipList.add(new HealthTip("Dental Care", "Brush your dog's teeth regularly to prevent dental problems and ensure good oral health."));
        healthTipList.add(new HealthTip("Hydration", "Always provide fresh water for your dog to keep them hydrated and healthy."));

        // Create and set the adapter
        HealthTipAdapter adapter = new HealthTipAdapter(healthTipList);
        listViewHealthTips.setAdapter(adapter);
    }

    // Custom adapter for ListView
    private class HealthTipAdapter extends ArrayAdapter<HealthTip> {
        public HealthTipAdapter(List<HealthTip> tips) {
            super(HealthTips.this, 0, tips);
        }

        @Override
        public View getView(int position, View convertView, ViewGroup parent) {
            if (convertView == null) {
                convertView = LayoutInflater.from(getContext()).inflate(R.layout.list_item_health_tip, parent, false);
            }

            HealthTip tip = getItem(position);

            TextView tipTitle = convertView.findViewById(R.id.textViewTipTitle);
            TextView tipDescription = convertView.findViewById(R.id.textViewTipDescription);

            tipTitle.setText(tip.getTitle());
            tipDescription.setText(tip.getDescription());

            return convertView;
        }
    }
}
