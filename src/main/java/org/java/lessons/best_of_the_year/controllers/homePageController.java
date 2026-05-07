package org.java.lessons.best_of_the_year.controllers;

import java.util.ArrayList;
import java.util.List;

import org.java.lessons.best_of_the_year.classes.BestPerson;
import org.java.lessons.best_of_the_year.classes.Movie;
import org.java.lessons.best_of_the_year.classes.Song;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Controller
@RequestMapping("/")
public class homePageController {

    @GetMapping
    public String bestPerson(Model model) {

        BestPerson mauriPiro = new BestPerson("Maurizio Piroddi");

        model.addAttribute("bestPerson", mauriPiro);

        return "homePage";

    }

    @GetMapping("/movies")
    public String allMovies(Model model) {

        model.addAttribute("title", "Movies");
        model.addAttribute("list", getBestMovies());

        return "list";

    }

    @GetMapping("/songs")
    public String allSongs(Model model) {

        model.addAttribute("title", "Songs");
        model.addAttribute("list", getBestSongs());

        return "list";

    }

    @GetMapping("/movies/{movieId}")
    public String getPageById(Model model, @PathVariable("movieId") int urlGetId) {

        Movie movie = findMovieById(urlGetId);

        model.addAttribute("movie", movie);

        return "findPageById";

    }

    private List<Movie> getBestMovies() {

        List<Movie> list = new ArrayList<Movie>();

        list.add(new Movie(1, "Clockwork Orange", "Thriller"));
        list.add(new Movie(2, "Eyes Wide Shut", "Thriller"));
        list.add(new Movie(3, "V for vendetta", "Thriller"));
        list.add(new Movie(4, "Matrix", "Fantasy"));

        return list;

    }

    private List<Song> getBestSongs() {

        List<Song> list = new ArrayList<Song>();

        list.add(new Song(1, "Killer Queen", "The Queen"));
        list.add(new Song(2, "Changes", "2Pac"));
        list.add(new Song(3, "Nique la BAC", "Lorenzo"));
        list.add(new Song(4, "British", "Dark Polo Gang"));

        return list;

    }

    private Movie findMovieById(int id) {

        for (Movie m : getBestMovies()) {
            if (m.getId() == id) {
                return m;
            }
        }

        return null;
    }

}