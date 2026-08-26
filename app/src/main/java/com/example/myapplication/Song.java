package com.example.myapplication;

public class Song {

    private String songName;
    private String artistName;
    private int image;

    public Song(String songName, String artistName, int image) {
        this.songName = songName;
        this.artistName = artistName;
        this.image = image;
    }

    public String getSongName() {
        return songName;
    }

    public String getArtistName() {
        return artistName;
    }

    public int getImage() {
        return image;
    }
}