package com.example.gamestoreapp.activity;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.gamestoreapp.R;
import com.example.gamestoreapp.adapter.GameAdapter;
import com.example.gamestoreapp.database.DatabaseHelper;
import com.example.gamestoreapp.model.Game;
import com.example.gamestoreapp.utils.Constants;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.util.ArrayList;
import java.util.List;

public class AdminMainActivity extends AppCompatActivity implements GameAdapter.OnGameClickListener {

    private RecyclerView recyclerView;
    private FloatingActionButton fabAddGame;
    private GameAdapter gameAdapter;
    private DatabaseHelper dbHelper;
    private List<Game> gameList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_main);

        // Set action bar title
        getSupportActionBar().setTitle("Admin - Nexus Game Store");
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        // Inisialisasi database
        dbHelper = new DatabaseHelper(this);

        // Inisialisasi view
        recyclerView = findViewById(R.id.recyclerViewGames);
        fabAddGame = findViewById(R.id.fabAddGame);
        gameList = new ArrayList<>();

        // Setup RecyclerView
        gameAdapter = new GameAdapter(gameList, this, true);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(gameAdapter);

        // Load games
        loadGames();

        // Setup FAB
        fabAddGame.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(AdminMainActivity.this, AddEditGameActivity.class);
                startActivityForResult(intent, Constants.REQUEST_ADD_GAME);
            }
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadGames();
    }

    private void loadGames() {
        gameList.clear();
        gameList.addAll(dbHelper.getAllGames());
        gameAdapter.notifyDataSetChanged();
    }

    @Override
    public void onGameClick(Game game) {
        // Edit game
        Intent intent = new Intent(this, AddEditGameActivity.class);
        intent.putExtra(Constants.KEY_GAME, game);
        startActivityForResult(intent, Constants.REQUEST_EDIT_GAME);
    }

    @Override
    public void onGameDelete(Game game) {
        // Delete game
        dbHelper.deleteGame(game.getId());
        loadGames();
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_admin, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();

        if (id == android.R.id.home) {
            // Handle back button
            onBackPressed();
            return true;
        } else if (id == R.id.action_logout) {
            // Logout
            Intent intent = new Intent(this, LoginActivity.class);
            startActivity(intent);
            finish();
            return true;
        }

        return super.onOptionsItemSelected(item);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode == Constants.RESULT_SUCCESS) {
            loadGames();
        }
    }
}