package com.example.puppalatedogfood.EducationalContentParts;

import android.content.Intent;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import android.view.View;
import android.widget.Button;
import android.widget.ListView;

import com.example.puppalatedogfood.MainHomeActivity;
import com.example.puppalatedogfood.R;
import com.example.puppalatedogfood.UserDashboardActivity;

public class EducationalContent extends AppCompatActivity {
    ListView listView1;
    Button btnbck;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_educational_content);


        btnbck = findViewById(R.id.btnck);
        listView1 = findViewById(R.id.lvpet);

        btnbck.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(EducationalContent.this, UserDashboardActivity.class);
                startActivity(intent);
            }
        });



        String[] dogList = {"Articles", "Videos", "Guides about dog Nutrients", "Different dog breeds", "Life Stages", "Dietary Requirements", "Health Tips"};
        int[] imageId = {R.drawable.articles, R.drawable.video, R.drawable.dognutrients, R.drawable.dfrntdogbreeds, R.drawable.lifecycle, R.drawable.dogdiet, R.drawable.healthtips};


        CustomAdapter adapter = new CustomAdapter(this, dogList, imageId);
        listView1.setAdapter(adapter);

        View mainView = findViewById(R.id.main);
        if (mainView != null) {
            ViewCompat.setOnApplyWindowInsetsListener(mainView, (v, insets) -> {
                Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
                v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
                return insets;
            });
        }
    }
}
