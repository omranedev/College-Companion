package com.example.myapplication;

public class VideoModel {

    private String videoName;
    private int videoResId;

    public VideoModel(String videoName, int videoResId) {
        this.videoName = videoName;
        this.videoResId = videoResId;
    }

    public String getVideoName() {
        return videoName;
    }

    public int getVideoResId() {
        return videoResId;
    }
}