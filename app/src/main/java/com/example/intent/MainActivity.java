package com.example.intent;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    EditText editText;
    EditText editText2;
    Button button;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);

            editText = findViewById(R.id.editTextText);
            editText2 = findViewById(R.id.editTextText2);
            String username = editText.getText().toString();
            String email = editText2.getText().toString();
            Intent intent = new Intent(this, MainActivity2.class);
            intent.putExtra("username", username);
            intent.putExtra("email",email);
            button = findViewById(R.id.button);
            button.setOnClickListener(v1 -> {
                startActivity(intent);
            });
            editText.setText("");
            editText2.setText("");

            return insets;
        });
    }
}