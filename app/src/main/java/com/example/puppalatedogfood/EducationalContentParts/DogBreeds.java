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

public class DogBreeds extends AppCompatActivity {

    private ListView listViewBreeds;
    private List<DogBreed> dogBreedList; // Use DogBreed here

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_dog_breeds);

        listViewBreeds = findViewById(R.id.listViewBreeds);

        // Create a list of dog breeds
        dogBreedList = new ArrayList<>();
        dogBreedList.add(new DogBreed("Labrador Retriever", "Friendly, Active, Outgoing"));
        dogBreedList.add(new DogBreed("German Shepherd", "Confident, Courageous, Smart"));
        dogBreedList.add(new DogBreed("Golden Retriever", "Intelligent, Friendly, Devoted"));
        dogBreedList.add(new DogBreed("Bulldog", "Docile, Willful, Friendly"));
        dogBreedList.add(new DogBreed("Beagle", "Curious, Friendly, Merry"));

        // Create and set the adapter
        DogBreedAdapter adapter = new DogBreedAdapter(dogBreedList);
        listViewBreeds.setAdapter(adapter);
    }

    // Custom adapter for ListView
    private class DogBreedAdapter extends ArrayAdapter<DogBreed> {
        public DogBreedAdapter(List<DogBreed> breeds) {
            super(DogBreeds.this, 0, breeds);
        }

        @Override
        public View getView(int position, View convertView, ViewGroup parent) {
            if (convertView == null) {
                convertView = LayoutInflater.from(getContext()).inflate(R.layout.list_item_dog_breed, parent, false);
            }

            DogBreed dogBreed = getItem(position);

            TextView breedName = convertView.findViewById(R.id.textViewBreedName);
            TextView breedDescription = convertView.findViewById(R.id.textViewBreedDescription);

            breedName.setText(dogBreed.getName());
            breedDescription.setText(dogBreed.getDescription());

            return convertView;
        }
    }
}
