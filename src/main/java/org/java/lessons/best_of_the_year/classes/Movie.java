package org.java.lessons.best_of_the_year.classes;

public class Movie {

    protected int id;
    protected String title;
    protected String genre;
    protected String imagePath;

    public Movie(int id, String title, String genre, String imagePath) {

        this.id = id;
        this.title = title;
        this.genre = genre;
        this.imagePath = imagePath;

    }

    public String getTitle() {
        return title;
    }

    public int getId() {
        return id;
    }

    public String getGenre() {
        return genre;
    }

    public String getImagePath() {
        return imagePath;
    }

    @Override
    public String toString() {
        return String.format("%s %s %s", id, title, genre);
    }

}
