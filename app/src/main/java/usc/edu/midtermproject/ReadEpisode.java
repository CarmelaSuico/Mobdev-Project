package usc.edu.midtermproject;

import android.content.Intent;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class ReadEpisode extends AppCompatActivity {
    ImageButton btnList, btnAudio;
    TextView epTitle;
    RecyclerView recyclerView;
    List<PanelEpModel> panelList = new ArrayList<>();

    // Audio variables
    MediaPlayer mediaPlayer;
    boolean isPlaying = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_read_episode);

        // Finding the IDs
        btnList = findViewById(R.id.btnlist);
        btnAudio = findViewById(R.id.btnaudio); // Make sure this ID is in your XML
        epTitle = findViewById(R.id.eptitle);
        recyclerView = findViewById(R.id.recyclerview);

        // Getting intent data
        Intent episodeIntent = getIntent();
        String episodeTitle = episodeIntent.getStringExtra("episodeTitle");
        epTitle.setText(episodeTitle);

        // Logic to assign correct panels AND correct audio
        setupContent(episodeTitle);

        // Recycler view setup
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        PanelAdapter adapter = new PanelAdapter(panelList);
        recyclerView.setAdapter(adapter);

        // Back button
        btnList.setOnClickListener(view -> finish());

        // Audio Button Logic
        btnAudio.setOnClickListener(v -> {
            if (mediaPlayer == null) {
                Toast.makeText(this, "No audio available for this episode", Toast.LENGTH_SHORT).show();
                return;
            }

            if (!isPlaying) {
                mediaPlayer.start();
                isPlaying = true;
                btnAudio.setImageResource(R.drawable.volume_up_24px); // Set to "playing" icon
                Toast.makeText(this, "Audio Playing", Toast.LENGTH_SHORT).show();
            } else {
                mediaPlayer.pause();
                isPlaying = false;
                btnAudio.setImageResource(R.drawable.volume_up_24px); // Set to "muted" icon
                Toast.makeText(this, "Audio Paused", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void setupContent(String title) {
        if (title == null) return;

        if (title.equals("Ep. 1 - Romance Dawn")) {
            // Panels
            panelList.add(new PanelEpModel(R.drawable.panel1));
            panelList.add(new PanelEpModel(R.drawable.panel2));
            panelList.add(new PanelEpModel(R.drawable.panel3));
            // Audio
            mediaPlayer = MediaPlayer.create(this, R.raw.onepieceaudioep1);

        } else if (title.equals("Ep.2 - They Call Him Strawhat Luffy")) {
            panelList.add(new PanelEpModel(R.drawable.ep2panel1));
            panelList.add(new PanelEpModel(R.drawable.ep2panel2));
            // Audio
            mediaPlayer = MediaPlayer.create(this, R.raw.onepieceep2);

        } else if (title.equals("Episode 1 - Uzomaki Naruto")) {
            panelList.add(new PanelEpModel(R.drawable.npanel1));
            panelList.add(new PanelEpModel(R.drawable.npanel2));
            // Audio
        }
    }

    @Override
    protected void onStop() {
        super.onStop();
        // Stop audio if user leaves the activity
        if (mediaPlayer != null && mediaPlayer.isPlaying()) {
            mediaPlayer.pause();
            isPlaying = false;
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        // VERY IMPORTANT: Release memory
        if (mediaPlayer != null) {
            mediaPlayer.release();
            mediaPlayer = null;
        }
    }
}