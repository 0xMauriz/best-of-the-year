package org.java.lessons.best_of_the_year.classes;

public class Song {

    protected int id;
    protected String title;
    protected String artist;
    protected String imagePath;

    public Song(int id, String title, String artist, String imagePath) {

        this.id = id;
        this.title = title;
        this.artist = artist;
        this.imagePath = imagePath;

    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getArtist() {
        return artist;
    }

    public String getImagePath() {
        return imagePath;
    }

    @Override
    public String toString() {

        return String.format("%s %s %s", id, title, artist);

    }

}
