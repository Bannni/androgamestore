package com.example.gamestoreapp.activity;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

import com.example.gamestoreapp.R;
import com.example.gamestoreapp.database.DatabaseHelper;
import com.example.gamestoreapp.model.Game;
import com.example.gamestoreapp.utils.Constants;

public class AddEditGameActivity extends AppCompatActivity {

    private EditText etTitle, etDescription, etPrice, etGenre, etRating, etImageUrl;
    private Button btnSave, btnCancel;

    private DatabaseHelper dbHelper;
    private Game currentGame;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_edit_game);

        // Set action bar
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        // Inisialisasi database
        dbHelper = new DatabaseHelper(this);

        // Inisialisasi view
        etTitle = findViewById(R.id.etTitle);
        etDescription = findViewById(R.id.etDescription);
        etPrice = findViewById(R.id.etPrice);
        etGenre = findViewById(R.id.etGenre);
        etRating = findViewById(R.id.etRating);
        etImageUrl = findViewById(R.id.etImageUrl);
        btnSave = findViewById(R.id.btnSave);
        btnCancel = findViewById(R.id.btnCancel);

        // Cek apakah edit atau add
        currentGame = (Game) getIntent().getSerializableExtra(Constants.KEY_GAME);

        if (currentGame != null) {
            // Edit mode
            getSupportActionBar().setTitle("Edit Game");
            populateFields(currentGame);
        } else {
            // Add mode
            getSupportActionBar().setTitle("Tambah Game Baru");
        }

        // Setup buttons
        btnSave.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (validateInput()) {
                    saveGame();
                }
            }
        });

        btnCancel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                setResult(Activity.RESULT_CANCELED);
                finish();
            }
        });
    }

    private void populateFields(Game game) {
        etTitle.setText(game.getTitle());
        etDescription.setText(game.getDescription());
        etPrice.setText(String.valueOf(game.getPrice()));
        etGenre.setText(game.getGenre());
        etRating.setText(String.valueOf(game.getRating()));
        etImageUrl.setText(game.getImageUrl());
    }

    private boolean validateInput() {
        String title = etTitle.getText().toString().trim();
        String description = etDescription.getText().toString().trim();
        String priceStr = etPrice.getText().toString().trim();
        String genre = etGenre.getText().toString().trim();
        String ratingStr = etRating.getText().toString().trim();

        if (title.isEmpty()) {
            etTitle.setError("Judul tidak boleh kosong");
            return false;
        }

        if (description.isEmpty()) {
            etDescription.setError("Deskripsi tidak boleh kosong");
            return false;
        }

        if (priceStr.isEmpty()) {
            etPrice.setError("Harga tidak boleh kosong");
            return false;
        }

        if (genre.isEmpty()) {
            etGenre.setError("Genre tidak boleh kosong");
            return false;
        }

        try {
            Double.parseDouble(priceStr);
        } catch (NumberFormatException e) {
            etPrice.setError("Harga harus angka");
            return false;
        }

        if (!ratingStr.isEmpty()) {
            try {
                double rating = Double.parseDouble(ratingStr);
                if (rating < 0 || rating > 5) {
                    etRating.setError("Rating harus antara 0-5");
                    return false;
                }
            } catch (NumberFormatException e) {
                etRating.setError("Rating harus angka");
                return false;
            }
        }

        return true;
    }

    private void saveGame() {
        String title = etTitle.getText().toString().trim();
        String description = etDescription.getText().toString().trim();
        double price = Double.parseDouble(etPrice.getText().toString().trim());
        String genre = etGenre.getText().toString().trim();
        String ratingStr = etRating.getText().toString().trim();
        String imageUrl = etImageUrl.getText().toString().trim();

        double rating = ratingStr.isEmpty() ? 0.0 : Double.parseDouble(ratingStr);

        if (currentGame != null) {
            // Update existing game
            currentGame.setTitle(title);
            currentGame.setDescription(description);
            currentGame.setPrice(price);
            currentGame.setGenre(genre);
            currentGame.setRating(rating);
            currentGame.setImageUrl(imageUrl.isEmpty() ? null : imageUrl);

            int rowsAffected = dbHelper.updateGame(currentGame);

            if (rowsAffected > 0) {
                Toast.makeText(this, "Game berhasil diupdate", Toast.LENGTH_SHORT).show();
                setResult(Constants.RESULT_SUCCESS);
                finish();
            } else {
                Toast.makeText(this, "Gagal mengupdate game", Toast.LENGTH_SHORT).show();
            }
        } else {
            // Add new game
            Game newGame = new Game();
            newGame.setTitle(title);
            newGame.setDescription(description);
            newGame.setPrice(price);
            newGame.setGenre(genre);
            newGame.setRating(rating);
            newGame.setImageUrl(imageUrl.isEmpty() ? null : imageUrl);

            long result = dbHelper.addGame(newGame);

            if (result != -1) {
                Toast.makeText(this, "Game berhasil ditambahkan", Toast.LENGTH_SHORT).show();
                setResult(Constants.RESULT_SUCCESS);
                finish();
            } else {
                Toast.makeText(this, "Gagal menambahkan game", Toast.LENGTH_SHORT).show();
            }
        }
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}