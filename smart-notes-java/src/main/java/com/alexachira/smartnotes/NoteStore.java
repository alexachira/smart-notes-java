package com.alexachira.smartnotes;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

public class NoteStore {
    private final Path dataFile;
    private final List<Note> notes = new ArrayList<Note>();
    private int nextId = 1;

    public NoteStore(Path dataFile) {
        this.dataFile = dataFile;
    }

    public void load() throws IOException {
        notes.clear();
        nextId = 1;

        if (!Files.exists(dataFile)) {
            return;
        }

        List<String> lines = Files.readAllLines(dataFile, StandardCharsets.UTF_8);
        for (String line : lines) {
            String[] fields = line.split("\t", -1);
            if (fields.length != 4) {
                continue;
            }
            int id = Integer.parseInt(fields[0]);
            notes.add(new Note(id, unescape(fields[1]), unescape(fields[2]), LocalDateTime.parse(fields[3])));
            nextId = Math.max(nextId, id + 1);
        }
    }

    public void save() throws IOException {
        if (dataFile.getParent() != null) {
            Files.createDirectories(dataFile.getParent());
        }

        List<String> lines = new ArrayList<String>();
        for (Note note : notes) {
            lines.add(note.getId() + "\t" + escape(note.getTitle()) + "\t" + escape(note.getBody()) + "\t" + note.getCreatedAt());
        }
        Files.write(dataFile, lines, StandardCharsets.UTF_8);
    }

    public Note add(String title, String body) {
        Note note = new Note(nextId++, title, body, LocalDateTime.now());
        notes.add(note);
        return note;
    }

    public List<Note> all() {
        return Collections.unmodifiableList(notes);
    }

    public List<Note> search(String term) {
        List<Note> results = new ArrayList<Note>();
        for (Note note : notes) {
            if (note.matches(term)) {
                results.add(note);
            }
        }
        return results;
    }

    public boolean delete(int id) {
        Iterator<Note> iterator = notes.iterator();
        while (iterator.hasNext()) {
            if (iterator.next().getId() == id) {
                iterator.remove();
                return true;
            }
        }
        return false;
    }

    private static String escape(String value) {
        return value.replace("\\", "\\\\").replace("\t", "\\t").replace("\n", "\\n");
    }

    private static String unescape(String value) {
        return value.replace("\\n", "\n").replace("\\t", "\t").replace("\\\\", "\\");
    }
}
