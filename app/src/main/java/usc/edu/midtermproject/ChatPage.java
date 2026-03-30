package usc.edu.midtermproject;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class ChatPage extends AppCompatActivity {
    // UI Elements
    EditText edSearchName;
    Button btnCancel;
    RecyclerView recyclerView;

    // Bottom Nav Elements
    ImageButton btnHome, btnProfile, btnChat;
    TextView txtHome, txtChat, txtProfile;

    // Data Elements
    ChatAdapter adapter;
    List<ChatModel> chatModelList = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_chat_page);

        // 1. Find all IDs (Top Section)
        edSearchName = findViewById(R.id.edsearchname);
        btnCancel = findViewById(R.id.btncancel);
        recyclerView = findViewById(R.id.recyclerview);

        // 2. Find all IDs (Bottom Navigation)
        btnHome = findViewById(R.id.btnhome);
        btnProfile = findViewById(R.id.btnprofile);
        btnChat = findViewById(R.id.btnchat);
        txtHome = findViewById(R.id.txthome);
        txtChat = findViewById(R.id.txtchat);
        // txtProfile = findViewById(R.id.txtprofile); // Only if you have this ID in bottom_button.xml

        // 3. Setup Initial Data
        chatModelList.add(new ChatModel("Monkey D. Luffy", "I'm hungry! Let's eat!", R.drawable.account_circle_24px));
        chatModelList.add(new ChatModel("Nami", "Check out this new map!", R.drawable.account_circle_24px));
        chatModelList.add(new ChatModel("Zoro", "I think I'm lost again...", R.drawable.account_circle_24px));
        chatModelList.add(new ChatModel("Sanji", "The food is ready!", R.drawable.account_circle_24px));

        // 4. Initialize Adapter & RecyclerView
        adapter = new ChatAdapter(chatModelList);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);

        // 5. Real-Time Search Logic (TextWatcher)
        edSearchName.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                filter(s.toString()); // Runs every time you type a letter
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });

        // 6. Cancel Button Logic
        btnCancel.setOnClickListener(v -> {
            edSearchName.setText(""); // This will trigger the filter to show everyone
            edSearchName.clearFocus();
        });

        // 7. Navigation Listeners
        btnHome.setOnClickListener(v -> {
            startActivity(new Intent(ChatPage.this, HomePage.class));
            finish();
        });

        btnProfile.setOnClickListener(v -> {
            startActivity(new Intent(ChatPage.this, ProfilePage.class));
        });

        // 8. Visual State (Highlight Chat Tab)
        btnChat.setSelected(true);
        if(txtChat != null) txtChat.setSelected(true);
    }

    // Filter Logic
    private void filter(String text) {
        List<ChatModel> filteredList = new ArrayList<>();
        for (ChatModel item : chatModelList) {
            // Case-insensitive check
            if (item.getUsername().toLowerCase().contains(text.toLowerCase())) {
                filteredList.add(item);
            }
        }
        adapter.filterList(filteredList);
    }
}