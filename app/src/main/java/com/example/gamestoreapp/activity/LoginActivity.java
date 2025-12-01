package com.example.gamestoreapp.activity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

import com.example.gamestoreapp.R;
import com.example.gamestoreapp.database.DatabaseHelper;
import com.example.gamestoreapp.utils.Constants;

public class LoginActivity extends AppCompatActivity {

    private EditText etUsername, etPassword;
    private Button btnLogin;
    private TextView tvError;
    private DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        // Inisialisasi view
        etUsername = findViewById(R.id.etUsername);
        etPassword = findViewById(R.id.etPassword);
        btnLogin = findViewById(R.id.btnLogin);
        tvError = findViewById(R.id.tvError);

        // Inisialisasi database helper
        dbHelper = new DatabaseHelper(this);

        // Setup login button
        btnLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String username = etUsername.getText().toString().trim();
                String password = etPassword.getText().toString().trim();

                if (username.isEmpty() || password.isEmpty()) {
                    showError("Username dan password tidak boleh kosong");
                    return;
                }

                // Authenticate user
                String userType = dbHelper.authenticateUser(username, password);

                if (userType != null) {
                    // Login berhasil
                    tvError.setVisibility(View.GONE);

                    // Navigasi berdasarkan user type
                    Intent intent;
                    if (userType.equals(Constants.USER_TYPE_ADMIN)) {
                        intent = new Intent(LoginActivity.this, AdminMainActivity.class);
                    } else {
                        intent = new Intent(LoginActivity.this, UserMainActivity.class);
                    }
                    startActivity(intent);
                    finish();

                    Toast.makeText(LoginActivity.this,
                            "Login berhasil sebagai " + userType,
                            Toast.LENGTH_SHORT).show();
                } else {
                    showError("Username atau password salah");
                }
            }
        });
    }

    private void showError(String message) {
        tvError.setText(message);
        tvError.setVisibility(View.VISIBLE);
    }
}