package com.example.myapplication.Fragment;

import android.media.MediaPlayer;
import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;

import com.example.myapplication.R;
import com.example.myapplication.Song;
import com.example.myapplication.SongAdapter;
import com.example.myapplication.SongClickListener;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class EntertainmentFragment extends Fragment {

    TextView tvEntertainmentSongName,tvEntertainmentStartTime,tvEntertainmentEndTime;
    ImageView ivEntertainmentSongCoverPage,ivEntertainmentPreviousButton,getIvEntertainmentBackwardButton, ivEntertainmentPlayButton,btnnEntertainmentForwardButton,btnnEntertainmentNextButton;
    ImageView ivShuffle;
    boolean isShuffle = false;
    ImageView ivRepeat;

    boolean isRepeat = false;
    SeekBar seekBar;
    RecyclerView rvSongs;
    ArrayList<Song> songList;
    SongAdapter adapter;
    MediaPlayer mediaPlayer;
    private static int currentIndex = 0;

    private static int sTime = 0, tTime  = 0, oTime =0,fTime = 5000, bTime = 5000;
    Handler handler = new Handler();

    private final int[] songs = {
            R.raw.nightchanges,
            R.raw.perfect,
            R.raw.believer,
            R.raw.faded,
            R.raw.memories
    };

    private final String[] songName = {
            "Night Changes",
            "Perfect",
            "Believer",
            "Faded",
            "Memories"
    };

    private final int[] songImage = {
            R.drawable.nightchanges,
            R.drawable.perfect,
            R.drawable.believer,
            R.drawable.faded,
            R.drawable.memories
    };

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.fragment_entertainment, container, false);
        Toast.makeText(getActivity(),"Entertainment Fragment Open",Toast.LENGTH_SHORT).show();


        tvEntertainmentSongName = view.findViewById(R.id.tvEntertainmentSongName);
        tvEntertainmentStartTime = view.findViewById(R.id.tvEntertainmentStartTime);
        tvEntertainmentEndTime = view.findViewById(R.id.tvTEntertainmentEndTime);
        seekBar = view.findViewById(R.id.seekBar);
        ivEntertainmentSongCoverPage = view.findViewById(R.id.ivEntertainmentSongCoverPage);
        ivEntertainmentPreviousButton = view.findViewById(R.id.ivEntertainmentPreviousButton);
        getIvEntertainmentBackwardButton = view.findViewById(R.id.btnEntertainmentBackwardButton);
        ivEntertainmentPlayButton = view.findViewById(R.id.btnnEntertainmentPlayButton);
        btnnEntertainmentForwardButton = view.findViewById(R.id.btnnEntertainmentForwardButton);
        btnnEntertainmentNextButton = view.findViewById(R.id.btnnEntertainmentNextButton);
        ivRepeat = view.findViewById(R.id.ivRepeat);
        ivShuffle = view.findViewById(R.id.ivShuffle);
        rvSongs = view.findViewById(R.id.rvSongs);


        loadSong();

        ivEntertainmentPlayButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(mediaPlayer.isPlaying())
                {
                    mediaPlayer.pause();
                    ivEntertainmentPlayButton.setImageResource(R.drawable.play);
                }
                else
                {
                    mediaPlayer.start();
                    ivEntertainmentPlayButton.setImageResource(R.drawable.pause);
                    handler.post(updateProgress);
                }
            }
        });
        btnnEntertainmentNextButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v)
            {
                if(isShuffle)
                {
                    currentIndex = (int)(Math.random() * songs.length);
                }
                else
                {
                    currentIndex++;

                    if(currentIndex >= songs.length)
                    {
                        currentIndex = 0;
                    }
                }

                loadSong();
            }
        });
        ivEntertainmentPreviousButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v)
            {
                currentIndex--;

                if (currentIndex <=  0)
                {
                    currentIndex = songs.length - 1;
                }
                loadSong();
            }
            });
        btnnEntertainmentForwardButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v)
            {
                int position = mediaPlayer.getCurrentPosition()+10000;

                if(position<mediaPlayer.getDuration())
                {
                    mediaPlayer.seekTo(position);
                }
                else
                {
                    Toast.makeText(getActivity(),"Song cannot jump Forward",Toast.LENGTH_SHORT).show();
                }
            }
        });
        getIvEntertainmentBackwardButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int position = mediaPlayer.getCurrentPosition()-10000;
                if(position>0)
                {
                    mediaPlayer.seekTo(position);
                }
                else
                {
                    Toast.makeText(getActivity(),"Song cannot jump backward",Toast.LENGTH_SHORT).show();
                }
            }
        });
        seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser)
            {
                if(fromUser)
                {
                    mediaPlayer.seekTo(progress);
                }
            }
            @Override
            public void onStartTrackingTouch(SeekBar seekBar)
            {

            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar)
            {

            }
        });
        ivShuffle.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                isShuffle = !isShuffle;

                if (isShuffle) {

                    Toast.makeText(getActivity(),
                            "Shuffle ON",
                            Toast.LENGTH_SHORT).show();

                    ivShuffle.setAlpha(1.0f);

                } else {

                    Toast.makeText(getActivity(),
                            "Shuffle OFF",
                            Toast.LENGTH_SHORT).show();

                    ivShuffle.setAlpha(0.5f);
                }
            }
        });
        ivRepeat.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                isRepeat = !isRepeat;

                if(isRepeat)
                {
                    ivRepeat.setAlpha(1.0f);

                    Toast.makeText(getActivity(),
                            "Repeat ON",
                            Toast.LENGTH_SHORT).show();
                }
                else
                {
                    ivRepeat.setAlpha(0.5f);

                    Toast.makeText(getActivity(),
                            "Repeat OFF",
                            Toast.LENGTH_SHORT).show();
                }

            }
        });

        songList = new ArrayList<>();

        songList.add(new Song("Night Changes","One Direction",R.drawable.nightchanges));

        songList.add(new Song("Perfect","Ed Sheeran",R.drawable.perfect));

        songList.add(new Song("Believer","Imagine Dragons",R.drawable.believer));

        songList.add(new Song("Faded","Alan Walker",R.drawable.faded));

        songList.add(new Song("Memories","Maroon 5",R.drawable.memories));

        adapter = new SongAdapter(getContext(), songList, new SongClickListener() {
            @Override
            public void onSongClick(int position) {

                currentIndex = position;

                loadSong();

            }
        });
        rvSongs.setLayoutManager(new LinearLayoutManager(getContext()));

        rvSongs.setAdapter(adapter);

        return view;
    }

    private void loadSong() {

        if (mediaPlayer != null) {
            handler.removeCallbacks(updateProgress);
            mediaPlayer.release();
        }

        mediaPlayer = MediaPlayer.create(getActivity(), songs[currentIndex]);

        tvEntertainmentSongName.setText(songName[currentIndex]);

        ivEntertainmentSongCoverPage.setImageResource(songImage[currentIndex]);

        seekBar.setMax(mediaPlayer.getDuration());

        tvEntertainmentStartTime.setText("0:00");

        tvEntertainmentEndTime.setText(formatTime(mediaPlayer.getDuration()));

        mediaPlayer.start();

        ivEntertainmentPlayButton.setImageResource(R.drawable.pause);

        handler.post(updateProgress);

        mediaPlayer.setOnCompletionListener(mp -> {

            if(isRepeat)
            {
                // Play the same song again
                loadSong();
            }
            else if(isShuffle)
            {
                currentIndex = (int)(Math.random() * songs.length);

                loadSong();
            }
            else
            {
                currentIndex++;

                if(currentIndex >= songs.length)
                {
                    currentIndex = 0;
                }

                loadSong();
            }

        });
    }

    private String formatTime(int time)
    {
        int minute = (time/1000)/60;
        int second = (time/1000) % 60;

        return  minute +":"+String.format("%02d",second);
    }
private final Runnable updateProgress = new Runnable() {
    @Override
    public void run() {
        if (mediaPlayer != null && mediaPlayer.isPlaying()) {
            int current = mediaPlayer.getCurrentPosition();
            seekBar.setProgress(current);
            tvEntertainmentStartTime.setText(formatTime(current));
            handler.postDelayed(this, 1000);
        }
    }
};

    @Override
    public void onPause() {
        super.onPause();

        if (mediaPlayer != null) {
            handler.removeCallbacks(updateProgress);
            if (mediaPlayer.isPlaying()) {
                mediaPlayer.stop();
            }
            mediaPlayer.release();
            mediaPlayer = null;
        }
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        handler.removeCallbacks(updateProgress);
        if(mediaPlayer != null)
        {
            mediaPlayer.release();
            mediaPlayer = null;
        }
    }
}
