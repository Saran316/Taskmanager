package com.example.taskmanager;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

import java.util.List;
import java.util.Map;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class TaskListActivity extends AppCompatActivity {

    ListView listView;
    Button btnAdd;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_task_list);

        listView = findViewById(R.id.taskListView);
        btnAdd = findViewById(R.id.btnAddTask);

        btnAdd.setOnClickListener(v ->
                startActivity(new Intent(this, AddTaskActivity.class)));

        loadTasks();
    }

    private void loadTasks() {
        SharedPreferences sp = getSharedPreferences("auth", MODE_PRIVATE);
        String token = sp.getString("token", "");

        RetrofitClient.getApi().getTasks(token)
                .enqueue(new Callback<List<Map<String, Object>>>() {
                    @Override
                    public void onResponse(Call<List<Map<String, Object>>> call,
                                           Response<List<Map<String, Object>>> response) {
                        if (response.isSuccessful()) {
                            ArrayAdapter<String> adapter =
                                    new ArrayAdapter<>(TaskListActivity.this,
                                            android.R.layout.simple_list_item_1);

                            for (Map<String, Object> task : response.body()) {
                                adapter.add(task.get("title").toString());
                            }
                            listView.setAdapter(adapter);
                        }
                    }

                    @Override
                    public void onFailure(Call<List<Map<String, Object>>> call,
                                          Throwable t) {
                        Toast.makeText(TaskListActivity.this,
                                "Error loading tasks", Toast.LENGTH_SHORT).show();
                    }
                });
    }
}
