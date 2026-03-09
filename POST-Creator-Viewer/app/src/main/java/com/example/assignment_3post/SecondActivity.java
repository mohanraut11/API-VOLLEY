package com.example.assignment_3post;

import android.app.AlertDialog;
import android.os.Bundle;
import android.widget.AdapterView;
import android.widget.ListView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.JsonArrayRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

public class SecondActivity extends AppCompatActivity {
    List<POSTModel> postList = new ArrayList<>();
    POSTAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_second);

        ListView listView = findViewById(R.id.viewList);
        adapter = new POSTAdapter(this, postList);
        listView.setAdapter(adapter);

        loadPosts();

        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            int userID = extras.getInt("userID", -1);
            int id = extras.getInt("id", 0);
            String title = extras.getString("title", "");
            String body = extras.getString("body", "");
            if (userID != -1 && !title.isEmpty()) {
                postList.add(0, new POSTModel(userID, id, title, body)); // show on top
                adapter.notifyDataSetChanged();
            }
        }

        listView.setOnItemClickListener((parent, view, position, id) -> {
            POSTModel p = postList.get(position);
            new AlertDialog.Builder(SecondActivity.this)
                    .setTitle(p.title)
                    .setMessage(p.body + "\n\nID: " + p.id + "\nUser: " + p.userID)
                    .setPositiveButton("OK", null)
                    .show();
        });
    }

    private void loadPosts() {
        String url = "https://jsonplaceholder.typicode.com/posts";
        RequestQueue queue = Volley.newRequestQueue(this);

        JsonArrayRequest getRequest = new JsonArrayRequest(
                Request.Method.GET, url, null,
                response -> {
                    try {
                        for (int i = 0; i < response.length(); i++) {
                            JSONObject obj = response.getJSONObject(i);
                            postList.add(new POSTModel(
                                    obj.getInt("userId"),
                                    obj.getInt("id"),
                                    obj.getString("title"),
                                    obj.getString("body")
                            ));
                        }
                        adapter.notifyDataSetChanged();
                    } catch (Exception e) {
                        e.printStackTrace();
                        Toast.makeText(this, "Error parsing posts", Toast.LENGTH_SHORT).show();
                    }
                },
                error -> Toast.makeText(this,
                        "Failed to load posts", Toast.LENGTH_SHORT).show()
        );

        queue.add(getRequest);
    }
}
