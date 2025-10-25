package com.example.puppalatedogfood.EducationalContentParts;

import android.os.Bundle;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.puppalatedogfood.R;

public class activity_article extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_article);

        TextView articleContent = findViewById(R.id.articleContent);

        String articleText = "\n\n\nArticles About Dog Nutrients and Dog Breeds\n\n\n\n" +
                "Dog Nutrients\n" +
                "Essential Nutrients for Dogs:\n" +
                "\n" +
                "Proteins: Essential for growth, muscle repair, and overall health.\n" +
                "Fats: Provide energy and support cell function.\n" +
                "Carbohydrates: Offer energy and aid in gastrointestinal health.\n" +
                "Vitamins and Minerals: Crucial for metabolic functions and bone health.\n" +
                "Water: Vital for hydration and bodily functions.\n" +
                "Understanding Dog Food Labels:\n" +
                "\n" +
                "Learn to read and interpret dog food labels to ensure your dog gets balanced nutrition.\n" +
                "Look for high-quality ingredients and avoid fillers and artificial additives.\n" +
                "Special Dietary Needs:\n" +
                "\n" +
                "Puppies: Require higher protein and fat content for growth.\n" +
                "Seniors: Need fewer calories but more fiber and joint-supporting nutrients.\n" +
                "Active Dogs: Benefit from higher protein and fat for sustained energy.\n" +
                "Common Nutritional Deficiencies:\n" +
                "\n" +
                "Signs of deficiencies in dogs and how to address them with diet adjustments.\n" +
                "Importance of regular vet check-ups to monitor nutrient levels.\n" +
                "Dog Breeds\n" +
                "Popular Dog Breeds and Their Nutritional Needs:\n" +
                "\n" +
                "Labrador Retrievers: High-energy breed needing a diet rich in protein and fats.\n" +
                "German Shepherds: Require a balanced diet to support their active lifestyle and prevent hip dysplasia.\n" +
                "Bulldogs: Prone to weight gain; need a diet low in fat and high in fiber.\n" +
                "Breed-Specific Health Concerns:\n" +
                "\n" +
                "Common health issues in specific breeds and how nutrition can help manage these conditions.\n" +
                "Importance of tailored diets for breeds with unique needs (e.g., large vs. small breeds).\n" +
                "Choosing the Right Dog Breed for Your Lifestyle:\n" +
                "\n" +
                "Guide to selecting a dog breed based on your living situation, activity level, and family dynamics.\n" +
                "Overview of breed temperaments and care requirements.\n" +
                "Training and Behavioral Tips for Different Breeds:\n" +
                "\n" +
                "Training strategies that work best for various breeds.\n" +
                "Understanding breed-specific behaviors and how to manage them effectively.\n" +
                "Sources and Further Reading\n" +
                "American Kennel Club (AKC):\n" +
                "\n" +
                "Extensive resources on dog breeds, their characteristics, and care requirements.\n" +
                "Articles on dog health, training, and nutrition.\n" +
                "The Dog Food Advisor:\n" +
                "\n" +
                "Reviews of different dog food brands and detailed information on dog nutrition.\n" +
                "Guides on choosing the best food for specific breeds and dietary needs.\n" +
                "PetMD:\n" +
                "\n" +
                "Articles on dog health, including nutrition and breed-specific care.\n" +
                "Tips on managing common health issues through diet.\n" +
                "Veterinary Websites and Blogs:\n" +
                "\n" +
                "Insights from veterinarians on maintaining optimal health and nutrition for dogs.\n" +
                "Up-to-date research on dog nutrition and health.";
        articleContent.setText(articleText);
    }
}
