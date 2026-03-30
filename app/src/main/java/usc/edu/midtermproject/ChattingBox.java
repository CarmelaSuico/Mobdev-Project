package usc.edu.midtermproject;

import android.os.Bundle;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class ChattingBox extends AppCompatActivity {
    // UI Elements
    ImageButton btnBack;
    ImageView btnSend;
    EditText edMessage;
    TextView txtUsername;

    // RecyclerView Elements
    RecyclerView recyclerView;
    MessageAdapter adapter;
    List<MessageModel> messageList = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_chatting_box);

        // 1. Find IDs
        btnBack = findViewById(R.id.btnback);
        btnSend = findViewById(R.id.btnsend);
        edMessage = findViewById(R.id.edmessage);
        txtUsername = findViewById(R.id.txtusernamebox);
        recyclerView = findViewById(R.id.chat_recyclerview);

        // 2. Set Username from Intent
        String receivedName = getIntent().getStringExtra("username");
        txtUsername.setText(receivedName != null ? receivedName : "Chat");

        // 3. Setup RecyclerView
        adapter = new MessageAdapter(messageList);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);

        // 4. Back Button
        btnBack.setOnClickListener(v -> finish());

        // 5. THE SEND BUTTON LOGIC
        btnSend.setOnClickListener(v -> {
            String text = edMessage.getText().toString().trim();

            if (!text.isEmpty()) {
                // Add the text to our list
                messageList.add(new MessageModel(text, true));

                // Tell the adapter to refresh the screen
                adapter.notifyItemInserted(messageList.size() - 1);

                // Scroll to the bottom so we see the new message
                recyclerView.scrollToPosition(messageList.size() - 1);

                // Clear the input box
                edMessage.setText("");
            }
        });
    }
}