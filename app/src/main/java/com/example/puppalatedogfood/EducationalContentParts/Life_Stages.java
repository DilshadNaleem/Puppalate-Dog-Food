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

public class Life_Stages extends AppCompatActivity {

    private ListView listViewLifeStages;
    private List<LifeStage> lifeStageList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_life_stages);

        listViewLifeStages = findViewById(R.id.listViewLifeStages);

        // Create a list of dog life stages
        lifeStageList = new ArrayList<>();
        lifeStageList.add(new LifeStage("Puppy", "0-6 months: Rapid growth and development, high energy."));
        lifeStageList.add(new LifeStage("Adolescent", "6 months - 2 years: Behavioral testing, increased independence."));
        lifeStageList.add(new LifeStage("Adult", "2-7 years: Stable behavior, peak health and energy."));
        lifeStageList.add(new LifeStage("Senior", "7+ years: Slower pace, may have health issues and decreased energy."));

        // Create and set the adapter
        LifeStageAdapter adapter = new LifeStageAdapter(lifeStageList);
        listViewLifeStages.setAdapter(adapter);
    }

    // Custom adapter for ListView
    private class LifeStageAdapter extends ArrayAdapter<LifeStage> {
        public LifeStageAdapter(List<LifeStage> stages) {
            super(Life_Stages.this, 0, stages);
        }

        @Override
        public View getView(int position, View convertView, ViewGroup parent) {
            if (convertView == null) {
                convertView = LayoutInflater.from(getContext()).inflate(R.layout.list_item_life_stage, parent, false);
            }

            LifeStage lifeStage = getItem(position);

            TextView lifeStageName = convertView.findViewById(R.id.textViewLifeStage);
            TextView lifeStageDescription = convertView.findViewById(R.id.textViewLifeStageDescription);

            lifeStageName.setText(lifeStage.getName());
            lifeStageDescription.setText(lifeStage.getDescription());

            return convertView;
        }
    }
}
