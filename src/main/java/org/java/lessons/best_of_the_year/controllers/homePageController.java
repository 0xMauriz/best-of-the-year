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

        BestPerson mauriPiro = new BestPerson("Maurizio Piroddi");

        model.addAttribute("bestPerson", mauriPiro);
        model.addAttribute("title", "Movies");
        model.addAttribute("list", getBestMovies());

        return "list";

    }

    @GetMapping("/songs")
    public String allSongs(Model model) {

        BestPerson mauriPiro = new BestPerson("Maurizio Piroddi");

        model.addAttribute("bestPerson", mauriPiro);
        model.addAttribute("title", "Songs");
        model.addAttribute("list", getBestSongs());

        return "list";

    }

    @GetMapping("/movies/{id}")
    public String getMovieById(Model model, @PathVariable("id") int urlGetId) {

        Movie movie = findMovieById(urlGetId);
        BestPerson mauriPiro = new BestPerson("Maurizio Piroddi");

        model.addAttribute("bestPerson", mauriPiro);
        model.addAttribute("title", "Movies");
        model.addAttribute("movie", movie);

        return "findPageById";

    }

    @GetMapping("/songs/{id}")
    public String getSongById(Model model, @PathVariable("id") int urlGetId) {

        Song song = findSongById(urlGetId);
        BestPerson mauriPiro = new BestPerson("Maurizio Piroddi");

        model.addAttribute("bestPerson", mauriPiro);
        model.addAttribute("title", "Songs");
        model.addAttribute("song", song);

        return "findPageById";

    }

    private List<Movie> getBestMovies() {

        List<Movie> list = new ArrayList<Movie>();

        list.add(new Movie(1, "Clockwork Orange", "Thriller", "/imgs/Clockwork-orange.jpeg"));
        list.add(new Movie(2, "Eyes Wide Shut", "Thriller", "/imgs/Eyes-wide-shut.jpeg"));
        list.add(new Movie(3, "V for vendetta", "Thriller", "/imgs/V-per-vendetta.jpeg"));
        list.add(new Movie(4, "Matrix", "Fantasy", "/imgs/Matrix.jpeg"));
        list.add(new Movie(5, "Il favoloso mondo di Amelie", "Drama", "/imgs/Il-favoloso-mondo-di-amelie.jpeg"));

        return list;

    }

    private List<Song> getBestSongs() {

        List<Song> list = new ArrayList<Song>();

        list.add(new Song(1, "Killer Queen", "The Queen", "/imgs/Killer-queen.jpeg"));
        list.add(new Song(2, "Changes", "2Pac", "/imgs/Changes.jpeg"));
        list.add(new Song(3, "Nique la BAC", "Lorenzo", "/imgs/Nique-la-BAC.jpeg"));
        list.add(new Song(4, "British", "Dark Polo Gang", "/imgs/British.jpeg"));
        list.add(new Song(5, "Miami", "Tokischa", "/imgs/Miami.jpeg"));

        return list;

    }

    private Movie findMovieById(int id) {

        for (Movie movie : getBestMovies()) {
            if (movie.getId() == id) {
                return movie;
            }
        }

        return null;
    }

    private Song findSongById(int id) {

        for (Song song : getBestSongs()) {

            if (song.getId() == id) {
                return song;
            }

        }

        return null;

    }

}