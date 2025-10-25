package com.example.puppalatedogfood.EducationalContentParts;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.MediaController;
import android.widget.VideoView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.puppalatedogfood.R;

public class Videos extends AppCompatActivity {

    private VideoView videoView, videoView1;
    private Button playButton, playButton1, btnBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_videos);

        videoView1 = findViewById(R.id.videoView1);
        playButton1 = findViewById(R.id.playButton1);
        videoView = findViewById(R.id.videoView);
        playButton = findViewById(R.id.playButton);
        btnBack = findViewById(R.id.btnBack2);

        // First video setup
        String videoPath1 = "android.resource://" + getPackageName() + "/" + R.raw.video;
        Uri uri1 = Uri.parse(videoPath1);
        videoView.setVideoURI(uri1);

        MediaController mediaController1 = new MediaController(this);
        videoView.setMediaController(mediaController1);
        mediaController1.setAnchorView(videoView);

        playButton.setOnClickListener(view -> videoView.start());

        // Second video setup
        String videoPath2 = "android.resource://" + getPackageName() + "/" + R.raw.video2;
        Uri uri2 = Uri.parse(videoPath2);
        videoView1.setVideoURI(uri2);

        MediaController mediaController2 = new MediaController(this);
        videoView1.setMediaController(mediaController2);
        mediaController2.setAnchorView(videoView1);

        playButton1.setOnClickListener(view -> videoView1.start());

        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Videos.this,EducationalContent.class);
                startActivity(intent);
            }
        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}
