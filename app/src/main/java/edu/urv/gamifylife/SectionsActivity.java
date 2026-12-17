package edu.urv.gamifylife;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.RecyclerView;

import edu.urv.gamifylife.model.DataSource;

public class SectionsActivity extends AppCompatActivity {

    private ActivityResultLauncher<Intent> activityResultLauncher;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_sections);

        ViewCompat.setOnApplyWindowInsetsListener(
                findViewById(R.id.sectionsContent), (v, insets) -> {

                    Insets systemBars = insets.getInsets(
                            WindowInsetsCompat.Type.systemBars());

                    v.setPadding(systemBars.left, systemBars.top,
                            systemBars.right, systemBars.bottom);

                    return insets;
                });

        activityResultLauncher = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(),
                result -> {

                    if (result.getResultCode() == Activity.RESULT_OK
                            && result.getData() != null) {

                        String section_id =
                                result.getData().getStringExtra("id");

                        double level =
                                DataSource.getInstance()
                                        .Recalculate(section_id);

                        // Exercise 9 - Refresh sections
                        SectionsFragment fragment =
                                (SectionsFragment) getSupportFragmentManager()
                                        .findFragmentById(
                                                R.id.fragmentContainerView);

                        if (fragment != null
                                && fragment.getView() instanceof RecyclerView) {

                            RecyclerView recyclerView =
                                    (RecyclerView) fragment.getView();

                            if (recyclerView.getAdapter() != null) {

                                recyclerView.getAdapter()
                                        .notifyDataSetChanged();
                            }
                        }
                    }
                }
        );
    }

    public void OpenObjectives(String section_id) {

        Intent intent = new Intent(
                SectionsActivity.this, ObjectivesActivity.class);

        intent.putExtra("id", section_id);

        activityResultLauncher.launch(intent);
    }
}