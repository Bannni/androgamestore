package com.example.gamestoreapp.activity;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.gamestoreapp.R;
import com.example.gamestoreapp.adapter.GameAdapter;
import com.example.gamestoreapp.database.DatabaseHelper;
import com.example.gamestoreapp.model.Game;
import java.util.ArrayList;
import java.util.List;

public class UserMainActivity extends AppCompatActivity implements GameAdapter.OnGameClickListener {

    private RecyclerView recyclerView;
    private GameAdapter gameAdapter;
    private DatabaseHelper dbHelper;
    private List<Game> gameList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_user_main);

        // Set action bar title
        getSupportActionBar().setTitle("Nexus Game Store");
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        // Inisialisasi database
        dbHelper = new DatabaseHelper(this);

        // Inisialisasi view
        recyclerView = findViewById(R.id.recyclerView);
        gameList = new ArrayList<>();

        // Setup RecyclerView
        gameAdapter = new GameAdapter(gameList, this, false);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(gameAdapter);

        // Load games
        loadGames();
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
        // Show game details
        Intent intent = new Intent(this, GameDetailActivity.class);
        intent.putExtra("game", game);
        startActivity(intent);
    }

    @Override
    public void onGameDelete(Game game) {
        // User tidak bisa delete
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_user, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();

        if (id == android.R.id.home) {
            onBackPressed();
            return true;
        } else if (id == R.id.action_logout) {
            Intent intent = new Intent(this, LoginActivity.class);
            startActivity(intent);
            finish();
            return true;
        }

        return super.onOptionsItemSelected(item);
    }
}