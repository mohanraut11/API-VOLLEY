package com.example.assignment_3post;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.content.Context;
import android.widget.TextView;

import androidx.annotation.NonNull;

import java.util.List;

public class POSTAdapter extends ArrayAdapter<POSTModel> {
    public POSTAdapter(Context context, List<POSTModel> posts) {
        super(context, 0, posts);
    }

    @NonNull
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(getContext())
                    .inflate(R.layout.list_items, parent, false);
        }

        POSTModel post = getItem(position);

        ((TextView) convertView.findViewById(R.id.postTitle))
                .setText(post.title);

        ((TextView) convertView.findViewById(R.id.postBody))
                .setText(post.body);

        ((TextView) convertView.findViewById(R.id.postId))
                .setText("ID: " + post.id + " | User: " + post.userID);

        return convertView;
    }
}
