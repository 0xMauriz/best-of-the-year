package org.java.lessons.best_of_the_year.classes;

public class Song {

    protected int id;
    protected String title;
    protected String artist;

    public Song(int id, String title, String artist) {

        this.id = id;
        this.title = title;
        this.artist = artist;

    }

    @Override
    public String toString() {

        return String.format("%s %s %s", id, title, artist);

    }

}
