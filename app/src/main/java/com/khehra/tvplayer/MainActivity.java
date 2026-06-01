package com.khejra.tvplayer;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText urlInput;
    Button loadBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        urlInput = findViewById(R.id.urlInput);
        loadBtn = findViewById(R.id.loadBtn);

        loadBtn.setOnClickListener(v -> {

            String url = urlInput.getText().toString().trim();

            if(url.isEmpty()){
                Toast.makeText(this,
                        "Enter M3U URL",
                        Toast.LENGTH_SHORT).show();
                return;
            }

            Toast.makeText(this,
                    "Loading Playlist...",
                    Toast.LENGTH_SHORT).show();
        });
    }
}
