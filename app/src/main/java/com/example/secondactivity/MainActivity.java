package com.example.secondactivity;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private EditText etData;
    private TextView tvData;
    private Button btnClick;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        etData = findViewById(R.id.etData);
        tvData = findViewById(R.id.textView);
        btnClick = findViewById(R.id.btnClick);

        // Get message from SecondActivity (if any)
        String received = getIntent().getStringExtra("MY_MESSAGE");
        if (received != null) {
            tvData.setText(received);
        }

        // Send message to SecondActivity
        btnClick.setOnClickListener(v -> {
            String str = etData.getText().toString().trim();
            Intent intent = new Intent(MainActivity.this, SecondActivity.class);
            intent.putExtra("MY_MESSAGE", str);
            startActivity(intent);
        });
    }
}
