package com.alexachira.smartnotes;

import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws IOException {
        Path dataFile = Paths.get("data", "notes.tsv");
        NoteStore store = new NoteStore(dataFile);
        store.load();

        System.out.println("Smart Notes Java");
        printHelp();

        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.print("> ");
            if (!scanner.hasNextLine()) {
                break;
            }

            String input = scanner.nextLine().trim();
            if (input.isEmpty()) {
                continue;
            }

            if ("exit".equalsIgnoreCase(input) || "quit".equalsIgnoreCase(input)) {
                store.save();
                System.out.println("Saved. Bye.");
                return;
            }

            handle(input, store);
        }
    }

    private static void handle(String input, NoteStore store) throws IOException {
        if ("help".equalsIgnoreCase(input)) {
            printHelp();
            return;
        }

        if ("list".equalsIgnoreCase(input)) {
            printNotes(store.all());
            return;
        }

        if (input.startsWith("add ")) {
            String[] parts = input.substring(4).split("\\|", 2);
            if (parts.length != 2) {
                System.out.println("Use: add Title | Body");
                return;
            }
            Note note = store.add(parts[0].trim(), parts[1].trim());
            store.save();
            System.out.println("Added note #" + note.getId());
            return;
        }

        if (input.startsWith("search ")) {
            printNotes(store.search(input.substring(7).trim()));
            return;
        }

        if (input.startsWith("delete ")) {
            try {
                int id = Integer.parseInt(input.substring(7).trim());
                boolean deleted = store.delete(id);
                store.save();
                System.out.println(deleted ? "Deleted note #" + id : "No note found for id " + id);
            } catch (NumberFormatException ex) {
                System.out.println("Use: delete 3");
            }
            return;
        }

        System.out.println("Unknown command. Type help.");
    }

    private static void printNotes(List<Note> notes) {
        if (notes.isEmpty()) {
            System.out.println("No notes found.");
            return;
        }
        for (Note note : notes) {
            System.out.println(note.getId() + ". " + note.getTitle());
            System.out.println("   " + note.getBody());
            System.out.println("   created " + note.getCreatedAt());
        }
    }

    private static void printHelp() {
        System.out.println("Commands: add Title | Body, list, search TERM, delete ID, help, exit");
    }
}
