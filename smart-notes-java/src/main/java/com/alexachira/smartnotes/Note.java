package com.alexachira.smartnotes;

import java.time.LocalDateTime;

public class Note {
    private final int id;
    private final String title;
    private final String body;
    private final LocalDateTime createdAt;

    public Note(int id, String title, String body, LocalDateTime createdAt) {
        this.id = id;
        this.title = title;
        this.body = body;
        this.createdAt = createdAt;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getBody() {
        return body;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public boolean matches(String term) {
        String lowerTerm = term.toLowerCase();
        return title.toLowerCase().contains(lowerTerm) || body.toLowerCase().contains(lowerTerm);
    }
}
