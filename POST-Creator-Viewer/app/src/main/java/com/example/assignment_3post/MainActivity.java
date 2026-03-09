package com.example.assignment_3post;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONObject;

public class MainActivity extends AppCompatActivity {

    EditText tInp, bInp, idInp;
    Button submit, view;
    TextView apiResponse;

    POSTModel lastPost = null;

    String postURL = "https://jsonplaceholder.typicode.com/posts";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        tInp = findViewById(R.id.titleInput);
        bInp = findViewById(R.id.bodyInput);
        idInp = findViewById(R.id.userIdInput);

        submit = findViewById(R.id.postSubmit);
        submit.setOnClickListener(v -> addPOST());

        view = findViewById(R.id.viewRequest);
        view.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, SecondActivity.class);
            startActivity(intent);
        });

        apiResponse = findViewById(R.id.apiResponse);
    }

    private void addPOST() {
        RequestQueue queue = Volley.newRequestQueue(this);

        JSONObject object = new JSONObject();
        try {
            object.put("title", tInp.getText().toString());
            object.put("body", bInp.getText().toString());
            object.put("userId", Integer.parseInt(idInp.getText().toString()));
        } catch (Exception e) {
            Log.e("JSON_ERROR", "Failed to build JSON object: ", e);
            Toast.makeText(this, "Error creating JSON", Toast.LENGTH_SHORT).show();
            return;
        }

        JsonObjectRequest postRequest = new JsonObjectRequest(
                Request.Method.POST,
                postURL,
                object,
                response -> {
                    Toast.makeText(this, "Successfully POSTed :)", Toast.LENGTH_LONG).show();
                    apiResponse.setText(response.toString());


                    try {
                        int userId = response.getInt("userId");
                        int id = response.getInt("id"); // usually JSONPlaceholder returns id=101
                        String title = response.getString("title");
                        String body = response.getString("body");
                        lastPost = new POSTModel(userId, id, title, body);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                },
                error -> {
                    Toast.makeText(this, "Error POSTing :(", Toast.LENGTH_LONG).show();
                    apiResponse.setText("Error POSTing:\n" + error.toString());
                }
        );
        queue.add(postRequest);
    }
}