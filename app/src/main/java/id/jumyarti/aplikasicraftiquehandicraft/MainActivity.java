package id.jumyarti.aplikasicraftiquehandicraft;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    Button btnExplore;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Halaman awal / welcome
        setContentView(R.layout.activity_main);

        btnExplore = findViewById(R.id.btnExplore);

        btnExplore.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, CatalogActivity.class);
            startActivity(intent);
        });
    }
}