package usc.edu.midtermproject;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class MangaDetails extends AppCompatActivity {

    ImageButton btnBack;
    ImageView mangaImg;
    TextView mangaTitle, mangaAuthor, mangaDescription, mangaGenre;
    RecyclerView recyclerView;
    List<EpisodeModel> episodeList = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_manga_details);

        //finding the id
        btnBack = findViewById(R.id.btnback);
        mangaImg = findViewById(R.id.mangeimg);
        mangaTitle = findViewById(R.id.mangatxttitle);
        mangaAuthor = findViewById(R.id.mangatxtauthor);
        mangaDescription = findViewById(R.id.mangatxtdecs);
        mangaGenre = findViewById(R.id.mangatxtgenre);
        recyclerView = findViewById(R.id.recyclerview);

        //btnback button
        btnBack.setOnClickListener(view -> {
            finish();
        });

        //getting intent place where tha data gets from the home page
        Intent mangaIntent = getIntent();
        String mangaName = mangaIntent.getStringExtra("mangaName");
        String mangaDescriptiontxt = mangaIntent.getStringExtra("mangaDescription");
        String mangaAuthorName = mangaIntent.getStringExtra("mangaAuthor");
        String mangaGenreTxt = mangaIntent.getStringExtra("mangaGenre");
        int image = mangaIntent.getIntExtra("mangaImage", 0);

        //setting the intent data to the text and image
        mangaImg.setImageResource(image);
        mangaTitle.setText(mangaName);
        mangaAuthor.setText(mangaAuthorName);
        mangaDescription.setText(mangaDescriptiontxt);
        mangaGenre.setText(mangaGenreTxt);

        //episode data
        if(mangaName.equals("One Piece")){
            episodeList.add(new EpisodeModel("Ep. 1 - Romance Dawn", "July 22,1997", R.drawable.opep));
            episodeList.add(new EpisodeModel("Ep.2 - They Call Him Strawhat Luffy", "July 29, 1997", R.drawable.opep));
        }else if(mangaName.equals("Naruto")){
            episodeList.add(new EpisodeModel("Episode 1 - Uzomaki Naruto", "September 1, 1999", R.drawable.nep));
        }

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        EpisodeAdapter adapter = new EpisodeAdapter(episodeList);
        recyclerView.setAdapter(adapter);
    }
}