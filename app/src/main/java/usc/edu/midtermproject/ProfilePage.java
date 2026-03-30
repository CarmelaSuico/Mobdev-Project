package usc.edu.midtermproject;

import android.os.Bundle;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class ProfilePage extends AppCompatActivity {

    TextView txtName;
    ImageButton btnBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile_page);

        btnBack = findViewById(R.id.btnback);

        btnBack.setOnClickListener(view -> {
            finish();
        });

        txtName = findViewById(R.id.txtname);
        String username = getIntent().getStringExtra("USER_NAME");
        txtName.setText(username);

    }
}