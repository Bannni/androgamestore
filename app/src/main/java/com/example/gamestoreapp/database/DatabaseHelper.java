package com.example.gamestoreapp.database;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import com.example.gamestoreapp.model.Game;
import java.util.ArrayList;
import java.util.List;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "GameStore.db";
    private static final int DATABASE_VERSION = 1;

    // Tabel Users
    public static final String TABLE_USERS = "users";
    public static final String COLUMN_USER_ID = "user_id";
    public static final String COLUMN_USERNAME = "username";
    public static final String COLUMN_PASSWORD = "password";
    public static final String COLUMN_USER_TYPE = "user_type";

    // Tabel Games
    public static final String TABLE_GAMES = "games";
    public static final String COLUMN_GAME_ID = "game_id";
    public static final String COLUMN_GAME_TITLE = "title";
    public static final String COLUMN_GAME_DESCRIPTION = "description";
    public static final String COLUMN_GAME_PRICE = "price";
    public static final String COLUMN_GAME_GENRE = "genre";
    public static final String COLUMN_GAME_RATING = "rating";
    public static final String COLUMN_GAME_IMAGE = "image_url";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        // Buat tabel users
        String createUsersTable = "CREATE TABLE " + TABLE_USERS + " (" +
                COLUMN_USER_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COLUMN_USERNAME + " TEXT UNIQUE NOT NULL, " +
                COLUMN_PASSWORD + " TEXT NOT NULL, " +
                COLUMN_USER_TYPE + " TEXT NOT NULL)";

        // Buat tabel games
        String createGamesTable = "CREATE TABLE " + TABLE_GAMES + " (" +
                COLUMN_GAME_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COLUMN_GAME_TITLE + " TEXT NOT NULL, " +
                COLUMN_GAME_DESCRIPTION + " TEXT, " +
                COLUMN_GAME_PRICE + " REAL NOT NULL, " +
                COLUMN_GAME_GENRE + " TEXT NOT NULL, " +
                COLUMN_GAME_RATING + " REAL DEFAULT 0.0, " +
                COLUMN_GAME_IMAGE + " TEXT)";

        db.execSQL(createUsersTable);
        db.execSQL(createGamesTable);

        // Tambahkan data default
        addDefaultData(db);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_USERS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_GAMES);
        onCreate(db);
    }

    private void addDefaultData(SQLiteDatabase db) {
        // Tambahkan admin dan user default
        addUser(db, "admin", "admin123", "admin");
        addUser(db, "user", "user123", "user");

        // Tambahkan beberapa game default
        addGame(db, "Cyberpunk 2077",
                "Open-world action-adventure RPG set in Night City",
                49.99, "RPG, Action", 4.5);

        addGame(db, "Call of Duty: Modern Warfare",
                "First-person shooter game with intense multiplayer",
                59.99, "FPS, Action", 4.7);

        addGame(db, "FIFA 24",
                "Football simulation game with realistic gameplay",
                39.99, "Sports, Simulation", 4.3);

        addGame(db, "The Legend of Zelda",
                "Open-world adventure game in Hyrule",
                59.99, "Adventure, RPG", 4.9);

        addGame(db, "Minecraft",
                "Sandbox game where you can build and explore",
                29.99, "Sandbox, Adventure", 4.8);
    }

    private void addUser(SQLiteDatabase db, String username, String password, String userType) {
        ContentValues values = new ContentValues();
        values.put(COLUMN_USERNAME, username);
        values.put(COLUMN_PASSWORD, password);
        values.put(COLUMN_USER_TYPE, userType);
        db.insert(TABLE_USERS, null, values);
    }

    private void addGame(SQLiteDatabase db, String title, String description,
                         double price, String genre, double rating) {
        ContentValues values = new ContentValues();
        values.put(COLUMN_GAME_TITLE, title);
        values.put(COLUMN_GAME_DESCRIPTION, description);
        values.put(COLUMN_GAME_PRICE, price);
        values.put(COLUMN_GAME_GENRE, genre);
        values.put(COLUMN_GAME_RATING, rating);
        db.insert(TABLE_GAMES, null, values);
    }

    // Fungsi untuk login
    public String authenticateUser(String username, String password) {
        SQLiteDatabase db = this.getReadableDatabase();
        String query = "SELECT " + COLUMN_USER_TYPE + " FROM " + TABLE_USERS +
                " WHERE " + COLUMN_USERNAME + " = ? AND " +
                COLUMN_PASSWORD + " = ?";

        Cursor cursor = db.rawQuery(query, new String[]{username, password});

        if (cursor.moveToFirst()) {
            String userType = cursor.getString(0);
            cursor.close();
            return userType;
        }
        cursor.close();
        return null;
    }

    // CRUD Operations for Games
    public long addGame(Game game) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_GAME_TITLE, game.getTitle());
        values.put(COLUMN_GAME_DESCRIPTION, game.getDescription());
        values.put(COLUMN_GAME_PRICE, game.getPrice());
        values.put(COLUMN_GAME_GENRE, game.getGenre());
        values.put(COLUMN_GAME_RATING, game.getRating());
        values.put(COLUMN_GAME_IMAGE, game.getImageUrl());

        return db.insert(TABLE_GAMES, null, values);
    }

    public List<Game> getAllGames() {
        List<Game> gameList = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        String query = "SELECT * FROM " + TABLE_GAMES + " ORDER BY " + COLUMN_GAME_TITLE;

        Cursor cursor = db.rawQuery(query, null);

        if (cursor.moveToFirst()) {
            do {
                Game game = new Game();
                game.setId(cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_GAME_ID)));
                game.setTitle(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_GAME_TITLE)));
                game.setDescription(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_GAME_DESCRIPTION)));
                game.setPrice(cursor.getDouble(cursor.getColumnIndexOrThrow(COLUMN_GAME_PRICE)));
                game.setGenre(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_GAME_GENRE)));
                game.setRating(cursor.getDouble(cursor.getColumnIndexOrThrow(COLUMN_GAME_RATING)));
                game.setImageUrl(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_GAME_IMAGE)));

                gameList.add(game);
            } while (cursor.moveToNext());
        }
        cursor.close();
        return gameList;
    }

    public int updateGame(Game game) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_GAME_TITLE, game.getTitle());
        values.put(COLUMN_GAME_DESCRIPTION, game.getDescription());
        values.put(COLUMN_GAME_PRICE, game.getPrice());
        values.put(COLUMN_GAME_GENRE, game.getGenre());
        values.put(COLUMN_GAME_RATING, game.getRating());
        values.put(COLUMN_GAME_IMAGE, game.getImageUrl());

        return db.update(TABLE_GAMES, values,
                COLUMN_GAME_ID + " = ?",
                new String[]{String.valueOf(game.getId())});
    }

    public int deleteGame(int gameId) {
        SQLiteDatabase db = this.getWritableDatabase();
        return db.delete(TABLE_GAMES,
                COLUMN_GAME_ID + " = ?",
                new String[]{String.valueOf(gameId)});
    }

    public Game getGameById(int gameId) {
        SQLiteDatabase db = this.getReadableDatabase();
        String query = "SELECT * FROM " + TABLE_GAMES +
                " WHERE " + COLUMN_GAME_ID + " = ?";

        Cursor cursor = db.rawQuery(query, new String[]{String.valueOf(gameId)});

        if (cursor.moveToFirst()) {
            Game game = new Game();
            game.setId(cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_GAME_ID)));
            game.setTitle(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_GAME_TITLE)));
            game.setDescription(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_GAME_DESCRIPTION)));
            game.setPrice(cursor.getDouble(cursor.getColumnIndexOrThrow(COLUMN_GAME_PRICE)));
            game.setGenre(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_GAME_GENRE)));
            game.setRating(cursor.getDouble(cursor.getColumnIndexOrThrow(COLUMN_GAME_RATING)));
            game.setImageUrl(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_GAME_IMAGE)));

            cursor.close();
            return game;
        }
        cursor.close();
        return null;
    }
}