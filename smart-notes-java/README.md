# Smart Notes Java

A small command-line note app written in Java. It stores notes locally, supports simple full-text search, and keeps the code dependency-free so it is easy to read and extend.

## Features

- Add notes with a title and body
- List notes with creation timestamps
- Search notes by title or body
- Delete notes by id
- Persist notes to `data/notes.tsv`

## Run

```bash
mvn compile exec:java
```

Example commands inside the app:

```text
add Grocery list | eggs, rice, spinach
list
search rice
delete 1
help
exit
```
