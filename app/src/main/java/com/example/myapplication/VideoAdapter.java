package com.example.myapplication;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class VideoAdapter extends RecyclerView.Adapter<VideoAdapter.ViewHolder> {

    ArrayList<VideoModel> videoList;
    OnVideoClickListener listener;

    public interface OnVideoClickListener {
        void onVideoClick(VideoModel video);
    }

    public VideoAdapter(ArrayList<VideoModel> videoList, OnVideoClickListener listener) {
        this.videoList = videoList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.video_item, parent, false);

        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {

        VideoModel video = videoList.get(position);

        holder.txtVideo.setText(video.getVideoName());

        holder.cardView.setOnClickListener(v -> {
            listener.onVideoClick(video);
        });
    }

    @Override
    public int getItemCount() {
        return videoList.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {

        TextView txtVideo;
        CardView cardView;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            txtVideo = itemView.findViewById(R.id.txtVideo);
            cardView = itemView.findViewById(R.id.cardView);
        }
    }
}