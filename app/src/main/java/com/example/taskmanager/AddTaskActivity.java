package com.example.taskmanager;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

import java.util.HashMap;
import java.util.Map;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;


public class AddTaskActivity extends AppCompatActivity {

    EditText etTitle, etDescription;
    Button btnSave;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_task);

        etTitle = findViewById(R.id.etTitle);
        etDescription = findViewById(R.id.etDescription);
        btnSave = findViewById(R.id.btnSave);

        btnSave.setOnClickListener(v -> saveTask());
    }

    private void saveTask() {
        SharedPreferences sp = getSharedPreferences("auth", MODE_PRIVATE);
        String token = sp.getString("token", "");

        Map<String, String> body = new HashMap<>();
        body.put("title", etTitle.getText().toString());
        body.put("description", etDescription.getText().toString());

        RetrofitClient.getApi().addTask(token, body)
                .enqueue(new Callback<Map<String, Object>>() {
                    @Override
                    public void onResponse(Call<Map<String, Object>> call,
                                           Response<Map<String, Object>> response) {
                        if (response.isSuccessful()) {
                            Toast.makeText(AddTaskActivity.this,
                                    "Task added", Toast.LENGTH_SHORT).show();
                            finish();
                        }
                    }

                    @Override
                    public void onFailure(Call<Map<String, Object>> call,
                                          Throwable t) {
                        Toast.makeText(AddTaskActivity.this,
                                "Error saving task", Toast.LENGTH_SHORT).show();
                    }
                });
    }
}
