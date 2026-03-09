package com.example.assignment_3post;

public class POSTModel {
    public String title, body;
    public int userID, id;

    public POSTModel(int userID, int id, String title, String body) {
        this.userID = userID;
        this.id = id;
        this.title = title;
        this.body = body;
    }
}
