package usc.edu.midtermproject;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Loginpage extends AppCompatActivity {

    ImageButton btnBack;
    Button btnLogin;
    EditText edpassword, edmailadd;

    TextView txtSigin;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_loginpage);

        btnLogin = findViewById(R.id.btnlogin);
        edpassword = findViewById(R.id.edpassword);
        edmailadd = findViewById(R.id.edemailadd);
        txtSigin = findViewById(R.id.txtsigin);
        btnBack = findViewById(R.id.btnback);

        btnBack.setOnClickListener(view -> {
            finish();
        });

        btnLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String email = edmailadd.getText().toString();
                String password = edpassword.getText().toString();

                if(email.isEmpty() && password.isEmpty()){
                    edmailadd.setError("Please enter email");
                    edpassword.setError("Please enter password");
                }else if(email.equals("admin") && password.equals("admin")){
                    Intent loginIntent = new Intent(Loginpage.this, HomePage.class);
                    loginIntent.putExtra("USER_NAME", email);
                    startActivity(loginIntent);

                    Toast.makeText(Loginpage.this, "Logging in " + email, Toast.LENGTH_SHORT).show();
                }else{
                    edmailadd.setError("Please enter correct email");
                    edpassword.setError("Please enter correct password");
                }
            }
        });
    }
}