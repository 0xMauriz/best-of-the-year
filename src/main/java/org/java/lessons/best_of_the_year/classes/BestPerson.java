package org.java.lessons.best_of_the_year.classes;

public class BestPerson {

    private String name;

    public BestPerson(String name) {
        this.name = name;
    }

    public String getBestPerson() {
        return name;
    }

    @Override
    public String toString() {
        return String.format("%s", name);
    }

}