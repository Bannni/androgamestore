package com.example.gamestoreapp.activity;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

import com.bumptech.glide.Glide;
import com.example.gamestoreapp.R;
import com.example.gamestoreapp.model.Game;
import com.example.gamestoreapp.utils.Constants;

public class GameDetailActivity extends AppCompatActivity {

    private ImageView ivGameImage;
    private TextView tvGameTitle, tvGameDescription, tvGameGenre, tvGamePrice, tvGameRating;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_game_detail);

        // Set action bar
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        // Inisialisasi view
        ivGameImage = findViewById(R.id.ivGameImage);
        tvGameTitle = findViewById(R.id.tvGameTitle);
        tvGameDescription = findViewById(R.id.tvGameDescription);
        tvGameGenre = findViewById(R.id.tvGameGenre);
        tvGamePrice = findViewById(R.id.tvGamePrice);
        tvGameRating = findViewById(R.id.tvGameRating);

        // Get game data
        Game game = (Game) getIntent().getSerializableExtra(Constants.KEY_GAME);

        if (game != null) {
            displayGameDetails(game);
        }
    }

    private void displayGameDetails(Game game) {
        // Load image
        if (game.getImageUrl() != null && !game.getImageUrl().isEmpty()) {
            Glide.with(this)
                    .load(game.getImageUrl())
                    .placeholder(R.drawable.ic_game_placeholder)
                    .into(ivGameImage);
        }

        // Set text
        tvGameTitle.setText(game.getTitle());
        tvGameDescription.setText(game.getDescription());
        tvGameGenre.setText("Genre: " + game.getGenre());
        tvGamePrice.setText(String.format("Harga: $%.2f", game.getPrice()));
        tvGameRating.setText(String.format("Rating: ⭐ %.1f/5.0", game.getRating()));

        // Set title
        getSupportActionBar().setTitle(game.getTitle());
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}