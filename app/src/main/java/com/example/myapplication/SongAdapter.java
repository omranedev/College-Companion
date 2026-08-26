package com.example.myapplication;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class SongAdapter extends RecyclerView.Adapter<SongAdapter.ViewHolder> {

    Context context;
    ArrayList<Song> songList;
    private SongClickListener listener;
    public SongAdapter(Context context,
                       ArrayList<Song> songList,
                       SongClickListener listener)
    {
        this.context = context;
        this.songList = songList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(context)
                .inflate(R.layout.song_item, parent, false);

        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {

        Song song = songList.get(position);

        holder.tvSongName.setText(song.getSongName());
        holder.tvSongArtistName.setText(song.getArtistName());
        holder. ivImageNightChanges.setImageResource(song.getImage());


        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                listener.onSongClick(position);

            }
        });

    }

    @Override
    public int getItemCount() {
        return songList.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {

        ImageView ivImageNightChanges;
        TextView tvSongName, tvSongArtistName;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            ivImageNightChanges= itemView.findViewById(R.id.ivImageNightChanges);
            tvSongName = itemView.findViewById(R.id.tvSongName);
            tvSongArtistName = itemView.findViewById(R.id.tvSongArtistName);
        }
    }
}