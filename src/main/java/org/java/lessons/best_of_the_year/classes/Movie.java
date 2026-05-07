package org.java.lessons.best_of_the_year.classes;

public class Movie {

    protected int id;
    protected String title;
    protected String genre;

    public Movie(int id, String title, String genre) {

        this.id = id;
        this.title = title;
        this.genre = genre;

    }

    public String getTitle() {
        return title;
    }

    public String getGenre() {
        return genre;
    }

    public int getId() {
        return id;
    }

    @Override
    public String toString() {
        return String.format("%s %s %s", id, title, genre);
    }

}
