package com.example.toolbarbegin;

import android.graphics.Color;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.widget.TextView;
import android.widget.Toast;
import androidx.constraintlayout.widget.ConstraintLayout;

public class MainActivity extends AppCompatActivity {

    private TextView infoText;
    private LinearLayout layout;
    private ImageView imageView;
    private boolean isFavorite = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        layout = findViewById(R.id.bg);
        imageView = findViewById(R.id.imageView);
        infoText = findViewById(R.id.infoText);
        setSupportActionBar(findViewById(R.id.my_toolbar));
    }

    // 1. Metoda tworząca menu na ekranie
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        MenuInflater inflater = getMenuInflater();
        inflater.inflate(R.menu.main_menu, menu); // Wskazujemy nasz plik XML
        return true; // Zwracamy true, żeby menu się wyświetliło
    }

    // 2. Metoda obsługująca kliknięcia w opcje
    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        // Pobieramy ID klikniętego elementu
        int id = item.getItemId();

        if (id == R.id.action_settings) {
            Toast.makeText(this, "Wybrano Ustawienia", Toast.LENGTH_SHORT).show();
            return true;
        }

        else if (id == R.id.action_favorite) {
            // Przechowujemy stan w polu klasy
            isFavorite = !isFavorite; // zmiana stanu

            if (isFavorite) {
                item.setIcon(R.drawable.baseline_favorite_24);
                Toast.makeText(this, "Dodano do ulubionych", Toast.LENGTH_SHORT).show();
            } else {
                item.setIcon(R.drawable.baseline_favorite_border_24);
                Toast.makeText(this, "Usunięto z ulubionych", Toast.LENGTH_SHORT).show();
            }
            return true;
        }

        else if (id == R.id.action_info) {
            if (infoText != null) {
                infoText.setText("Aplikacja stworzona przez: Jana Kowalskiego");
                layout.setBackgroundColor(Color.parseColor("#ADD8E6"));
            } else {
                Toast.makeText(this, "Aplikacja stworzona przez: Jana Kowalskiego", Toast.LENGTH_SHORT).show();
            }
            return true;
        }
        else if (id == R.id.action_exit) {
            finish(); // Zamyka bieżącą aktywność (to nie zawsze = "ubij aplikację")
            return true;
        }

        else if (id == R.id.action_red) {
            infoText.setText("Red");
            layout.setBackgroundColor(Color.parseColor("#FF0000"));
            return true;
        }
        else if (id == R.id.action_green) {
            infoText.setText("Green");
            layout.setBackgroundColor(Color.parseColor("#00FF00"));
            return true;
        }
        else if (id == R.id.action_blue) {
            infoText.setText("Blue");
            layout.setBackgroundColor(Color.parseColor("#0000FF"));
            return true;
        }
        else if (id == R.id.action_image) {
            item.setChecked(!item.isChecked());
            if (item.isChecked()) {
                imageView.setVisibility(View.VISIBLE);
            } else {
                imageView.setVisibility(View.GONE);
            }
        }


        return super.onOptionsItemSelected(item);
    }
}