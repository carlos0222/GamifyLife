package edu.urv.gamifylife;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import edu.urv.gamifylife.model.DataSource;
import edu.urv.gamifylife.model.DataSourceFactory;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        DataSource data = DataSourceFactory.getDataSource(
                DataSource.DataSourceType.HARDCODED);
        data.loadModel();

        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(
                findViewById(R.id.loginContent), (v, insets) -> {

                    Insets systemBars = insets.getInsets(
                            WindowInsetsCompat.Type.systemBars());

                    v.setPadding(systemBars.left, systemBars.top,
                            systemBars.right, systemBars.bottom);

                    return insets;
                });

        // Obtener los componentes de la interfaz
        Button btnLogin = findViewById(R.id.btnLogin);
        EditText edUserName = findViewById(R.id.edUserName);
        EditText edPasswd = findViewById(R.id.edPasswd);

        // Detectar cuando se pulsa el boton Login
        btnLogin.setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View v) {

                String username = edUserName.getText().toString();
                String password = edPasswd.getText().toString();

                // Comprobar usuario y contraseña
                if (username.equals("login") &&
                        password.equals("password")) {

                    Intent intent = new Intent(
                            MainActivity.this,
                            SectionsActivity.class);

                    startActivity(intent);

                } else {

                    Toast.makeText(MainActivity.this,
                            "Incorrect username or password",
                            Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}
