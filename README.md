# Assignment 2: Music Playlist (OOP in Java)

## Description
This project is a Java 17+ console application implementing a music playlist system using Object-Oriented Programming principles. It consists of three main domain classes (`Artist`, `Song`, `Playlist`), a demonstration program (`Main`), and a test suite (`LabTests`). The project demonstrates encapsulation with private fields and validation, aggregation between playlists and songs, defensive copying of arrays, and shared object references across multiple playlists.

## UML Class Diagram
![UML Class Diagram](docs/classes.png)

## How to Compile and Run
```bash
javac -d out src/*.java
java -cp out Main
java -cp out LabTests

Why can getArtist() return the Artist object directly, while getSongs() must return a copy of the array?
The Artist class is immutable (all its fields are private final and it has no setter methods), so returning a direct reference is safe because the caller cannot modify the artist's state. In contrast, an array (Song[]) is mutable in Java; if getSongs() returned the internal array directly, external code could overwrite elements (e.g., set songs[0] = null) and corrupt the playlist's internal state. Returning a copy protects encapsulation.
Why is the relationship between Playlist and Song aggregation?
Aggregation represents a "has-a" relationship where the child objects can exist independently of the parent. A Song object can exist without belonging to any Playlist, and the same Song instance can be shared across multiple playlists at the same time. Removing a song from a playlist (or deleting the playlist) does not destroy the song itself.
One bug encountered and how it was fixed:
3. **One bug encountered and how it was fixed:**
   I didn't have one major logic bug, but I ran into a lot of compilation errors due to small typos and syntax mistakes across my classes, as well as some issues while writing `Main.java`. I fixed them step by step by reading the compiler error messages, checking method signatures and syntax, and testing the output until everything compiled and passed all tests cleanly.
AI Usage
I used gemini as a study assistant only to understand UML diagram requirements, review my class structure, debug compilation/logic issues, and format this README. 