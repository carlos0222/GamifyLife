package edu.urv.gamifylife;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class ObjectivesActivity extends AppCompatActivity {

    public String section_id = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        section_id = getIntent().getStringExtra("id");

        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_objectives);

        ViewCompat.setOnApplyWindowInsetsListener(
                findViewById(R.id.objectivesContent), (v, insets) -> {

                    Insets systemBars = insets.getInsets(
                            WindowInsetsCompat.Type.systemBars());

                    v.setPadding(systemBars.left, systemBars.top,
                            systemBars.right, systemBars.bottom);

                    return insets;
                });

        // Change background
        ImageView back = findViewById(R.id.background_objectives);

        if ("1".equals(section_id)) {

            back.setImageResource(R.drawable.back_health);

        } else if ("2".equals(section_id)) {

            back.setImageResource(R.drawable.back_work);

        } else {

            back.setImageResource(R.drawable.back_social);
        }

        // Exit button
        Button btnExit = findViewById(R.id.btnExit);

        btnExit.setOnClickListener(v -> {

            Intent intent = new Intent();

            intent.putExtra("id", section_id);

            setResult(Activity.RESULT_OK, intent);

            finish();
        });
    }
}