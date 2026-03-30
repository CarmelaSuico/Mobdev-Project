package usc.edu.midtermproject;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class HomePage extends AppCompatActivity {
    ImageButton btnHome, btnProfile, btnChat;
    TextView txtHome;
    ImageView Logo;
    RecyclerView recyclerView;

    List<mangaModel> mangaMList = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home_page);

        //finding the id
        Logo = findViewById(R.id.logo);
        recyclerView = findViewById(R.id.recyclerview);

        //data: image and name
        mangaMList.add(new mangaModel("One Piece",
                "It follows the adventures of Monkey D. Luffy and his crew, the Straw Hats, as he explores the Grand Line in search of the mythical treasure known as the \"One Piece\" to become the next King of the Pirates.",
                "Author: Eiichiro Oda",
                "Genre: Shonen, Adventure, Fastasy",
                R.drawable.onepiece));

        mangaMList.add(new mangaModel("Naruto",
                "It tells the story of Naruto Uzumaki, a young, socially isolated ninja who seeks recognition from his peers and dreams of becoming the Hokage, the leader of his village.",
                "Author: Masashi Kishimoto",
                "Genre: Action, Adventure, Fantasy",
                R.drawable.naruto));

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        MangaAdapter adapter = new MangaAdapter(mangaMList);
        recyclerView.setAdapter(adapter);

        //bottom buttons
        btnHome = findViewById(R.id.btnhome);
        txtHome = findViewById(R.id.txthome);
        btnProfile = findViewById(R.id.btnprofile);
        btnChat = findViewById(R.id.btnchat);


        // Initial state: Home is selected/green
        btnHome.setSelected(true);
        txtHome.setSelected(true);

        btnHome.setOnClickListener(v -> {
            // Handle click
            resetButtons(); // Method to turn others grey
            btnHome.setSelected(true);
            txtHome.setSelected(true);
            });

        String username = getIntent().getStringExtra("USER_NAME");

        btnProfile.setOnClickListener(v -> {
            Intent profileintent = new Intent(HomePage.this, ProfilePage.class);
            profileintent.putExtra("USER_NAME", username);
            startActivity(profileintent);
        });

        btnChat.setOnClickListener(v -> {
            Intent chatintent = new Intent(HomePage.this, ChatPage.class);
            startActivity(chatintent);
        });

    }

        private void resetButtons() {
            btnHome.setSelected(false);
            txtHome.setSelected(false);
        }
}