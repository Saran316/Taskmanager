package com.example.taskmanager;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

import java.util.HashMap;
import java.util.Map;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MainActivity extends AppCompatActivity {

    EditText etUsername, etPassword;
    Button btnLogin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etUsername = findViewById(R.id.etUsername);
        etPassword = findViewById(R.id.etPassword);
        btnLogin = findViewById(R.id.btnLogin);

        btnLogin.setOnClickListener(v -> login());
    }

    private void login() {
        Map<String, String> body = new HashMap<>();
        body.put("username", etUsername.getText().toString());
        body.put("password", etPassword.getText().toString());

        RetrofitClient.getApi().login(body)
                .enqueue(new Callback<Map<String, String>>() {
                    @Override
                    public void onResponse(Call<Map<String, String>> call,
                                           Response<Map<String, String>> response) {
                        if (response.isSuccessful()) {
                            String token = "Bearer " + response.body().get("access");
                            SharedPreferences sp = getSharedPreferences("auth", MODE_PRIVATE);
                            sp.edit().putString("token", token).apply();

                            startActivity(new Intent(MainActivity.this,
                                    TaskListActivity.class));
                            finish();
                        } else {
                            Toast.makeText(MainActivity.this,
                                    "Login failed", Toast.LENGTH_SHORT).show();
                        }
                    }

                    @Override
                    public void onFailure(Call<Map<String, String>> call,
                                          Throwable t) {
                        Toast.makeText(MainActivity.this,
                                "Server error", Toast.LENGTH_SHORT).show();
                    }
                });
    }
}
