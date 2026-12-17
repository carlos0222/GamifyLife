package edu.urv.gamifylife;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class ObjectivesActivity extends AppCompatActivity {

    private String section_id;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_objectives);

        ViewCompat.setOnApplyWindowInsetsListener(
                findViewById(R.id.main), (v, insets) -> {

                    Insets systemBars = insets.getInsets(
                            WindowInsetsCompat.Type.systemBars());

                    v.setPadding(systemBars.left, systemBars.top,
                            systemBars.right, systemBars.bottom);

                    return insets;
                });

        // Exercise 8.7.2 - Receive the section ID
        section_id = getIntent().getStringExtra("id");

        // Exercise 8.7.3 - Return the result
        Button btnExit = findViewById(R.id.btnExit);

        btnExit.setOnClickListener(v -> {

            Intent intent = new Intent();

            intent.putExtra("id", section_id);

            setResult(Activity.RESULT_OK, intent);

            finish();
        });
    }
}