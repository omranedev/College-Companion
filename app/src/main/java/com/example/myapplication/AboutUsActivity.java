package com.example.myapplication;

import android.net.Uri;
import android.os.Bundle;
import android.widget.MediaController;
import android.widget.VideoView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class AboutUsActivity extends AppCompatActivity {

    private VideoView videoView;
    private RecyclerView recyclerView;
    private ArrayList<VideoModel> videoList;
    private MediaController mediaController;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_about_us);

        // Initialize Views
        videoView = findViewById(R.id.vvaboutusVideo);
        recyclerView = findViewById(R.id.recyclerViewVideos);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        // Create MediaController only once
        mediaController = new MediaController(this);
        videoView.setMediaController(mediaController);
        mediaController.setAnchorView(videoView);

        // Video List
        videoList = new ArrayList<>();
        videoList.add(new VideoModel("Coding 1", R.raw.video1));
        videoList.add(new VideoModel("Mantra", R.raw.video2));
        videoList.add(new VideoModel("Hanuman Mantra", R.raw.video3));
        videoList.add(new VideoModel("Coding 2", R.raw.video4));


        // RecyclerView Adapter
        VideoAdapter adapter = new VideoAdapter(videoList, video -> {

            Uri uri = Uri.parse(
                    "android.resource://" + getPackageName() + "/" + video.getVideoResId());

            videoView.setVideoURI(uri);

            videoView.setOnPreparedListener(mp -> {
                mediaController.setAnchorView(videoView);
                mediaController.show(3000);
                videoView.start();
            });

        });

        recyclerView.setAdapter(adapter);

        // Play first video automatically
        Uri firstVideo = Uri.parse(
                "android.resource://" + getPackageName() + "/" + R.raw.video1);

        videoView.setVideoURI(firstVideo);

        videoView.setOnPreparedListener(mp -> {
            mediaController.setAnchorView(videoView);
            mediaController.show(3000);
            videoView.start();
        });
    }
}