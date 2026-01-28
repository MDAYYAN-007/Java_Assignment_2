package service;

import model.*;
import util.CSVReaderUtil;

import java.time.LocalDate;
import java.time.Period;
import java.util.*;

public class MovieService {

    // Maps to Store the Data as ID and Objects
    private Map<Integer, Movie> movies = new HashMap<>();
    private Map<Integer, Actor> actors = new HashMap<>();
    private Map<Integer, Director> directors = new HashMap<>();

    // Load All Databases
    public void loadAllData() {
        loadActors();
        loadDirectors();
        loadMovies();
    }

    // Loading Actors Database
    private void loadActors() {
        for (String[] row : CSVReaderUtil.readCSV("data/actors_large.csv")) {
            int id = Integer.parseInt(row[0]);
            actors.put(id,
                    new Actor(
                            id,
                            row[1],
                            LocalDate.parse(row[2]),
                            row[3]
                    )
            );
        }
    }

    private void loadDirectors() {
        for (String[] row : CSVReaderUtil.readCSV("data/directors_large.csv")) {
            int id = Integer.parseInt(row[0]);
            directors.put(id,
                    new Director(
                            id,
                            row[1],
                            LocalDate.parse(row[2]),
                            row[3]
                    )
            );
        }
    }

    // Loading Movies Database
    private void loadMovies() {

        for (String line : CSVReaderUtil.readRawLines("data/movies_large.csv")) {

            String[] parts = line.split(",", 8);

            int movieId = Integer.parseInt(parts[0]);
            String title = parts[1];
            int year = Integer.parseInt(parts[2]);
            String genre = parts[3];
            double rating = Double.parseDouble(parts[4]);
            int duration = Integer.parseInt(parts[5]);
            int directorId = Integer.parseInt(parts[6]);

            String actorPart = parts[7].replace("\"", "").trim();
            List<Integer> actorIds = new ArrayList<>();

            for (String id : actorPart.split(",")) {
                actorIds.add(Integer.parseInt(id.trim()));
            }

            movies.put(movieId,
                    new Movie(movieId, title, year, genre, rating, duration, directorId, actorIds));
        }
    }

    public void printDataLoaded() {
        System.out.println("\nData loaded successfully");
        System.out.println("Movies count: " + movies.size());
        System.out.println("Actors count: " + actors.size());
        System.out.println("Directors count: " + directors.size());
    }

    public void getMovieInfo(String input) {
        Movie movie = null;

        if (input.matches("\\d+")) {
            movie = movies.get(Integer.parseInt(input));
        } else {
            input = input.toLowerCase().trim();
            for (Movie m : movies.values()) {
                if (m.getTitle().toLowerCase().trim().equals(input)) {
                    movie = m;
                }
            }
        }

        if (movie == null) {
            System.out.println("\nMovie Not Found!");
        } else {
            System.out.println("\nMovie Found!!");
            System.out.println("Title: " + movie.getTitle());
            System.out.println("Release Year: " + movie.getReleaseYear());
            System.out.println("Genre: " + movie.getGenre());
            System.out.println("Rating: " + movie.getRating());
            System.out.println("Duration: " + movie.getDuration());

            Director director = null;
            for (Director d : directors.values()) {
                if (d.getDirectorId() == movie.getDirectorId()) {
                    director = d;
                }
            }

            if (director == null) {
                System.out.println("\nDirector Data Noe Found!!");
            } else {
                System.out.println("\nDirector");
                System.out.println("Name: " + director.getName());
                System.out.println("Date Of Birth: " + director.getDateOfBirth());
                System.out.println("Nationality: " + director.getNationality());
            }

            boolean actorsFound = false;

            System.out.println("\nActors");
            for (int actorId : movie.getActorIds()) {
                Actor actor = null;
                if (actors.containsKey(actorId)) {
                    actorsFound = true;
                    actor = actors.get(actorId);
                    System.out.println("Name: " + actor.getName() + " | Date Of Birth: " + actor.getDateOfBirth() + " | Nationality: " + actor.getNationality());
                }
            }

            if (!actorsFound) {
                System.out.println("No Actors Found!!");
            }

        }
    }

    public void getTopTenRatedMovies() {

        if (movies.isEmpty()) {
            System.out.println("No Movies Found!!");
        }

        ArrayList<Movie> movieList = new ArrayList<>(movies.values());
        movieList.sort((m1, m2) -> (Double.compare(m2.getRating(), m1.getRating())));

        int limit = 10 > movies.size() ? movies.size() : 10;

        for (int i = 0; i < limit; i++) {
            Movie movie = movieList.get(i);
            System.out.println("\nMovie " + (i + 1));
            System.out.println("Title: " + movie.getTitle());
            System.out.println("Release Year: " + movie.getReleaseYear());
            System.out.println("Genre: " + movie.getGenre());
            System.out.println("Rating: " + movie.getRating());
            System.out.println("Duration: " + movie.getDuration());
        }
    }

    public void getMoviesByGenre(String input) {

        boolean moviesFound = false;

        System.out.println("Movies in genre " + input + ": ");

        input = input.trim().toLowerCase();

        for (Movie movie : movies.values()) {
            if (movie.getGenre().trim().toLowerCase().equals(input)) {
                moviesFound = true;
                System.out.println("- " + movie.getTitle() + " | " + movie.getReleaseYear() + " | " + movie.getRating() + " | " + movie.getDuration());
            }
        }

        if (!moviesFound) {
            System.out.println("No movies found!!");
        }
    }

    public void getMoviesByDirectorName(String name) {
        name = name.toLowerCase().trim();

        int directorId = -1;
        for (Director director : directors.values()) {
            if (director.getName().trim().toLowerCase().contains(name)) {
                directorId = director.getDirectorId();
                name = director.getName();
            }
        }

        if (directorId == -1) {
            System.out.println("No director found!!");
        } else {
            System.out.println("Movies directed by " + name + " are:");
            for (Movie movie : movies.values()) {
                if (movie.getDirectorId() == directorId) {
                    System.out.println("- " + movie.getTitle() + " | " + movie.getReleaseYear() + " | " + movie.getRating() + " | " + movie.getGenre() + " | " + movie.getDuration());
                }
            }
        }
    }

    public void getMoviesByReleaseYear(int year) {
        boolean foundMovies = false;

        System.out.println("Movies in the year " + year + ": ");
        for (Movie movie : movies.values()) {
            if (movie.getReleaseYear() == year) {
                foundMovies = true;
                System.out.println("- " + movie.getTitle() + " | " + movie.getRating() + " | " + movie.getGenre() + " | " + movie.getDuration());
            }
        }
        if (!foundMovies) {
            System.out.println("No movies found in th year " + year + ".");
        }
    }

    public void getMoviesByReleaseYearRange(String range) {
        String[] years = range.trim().split("-", 2);
        int start = Integer.parseInt(years[0].trim());
        int end = Integer.parseInt((years)[1].trim());

        if (start > end) {
            int temp = start;
            start = end;
            end = temp;
        }

        for (int i = start; i <= end; i++) {
            boolean foundMovies = false;

            System.out.println("\nMovies in the year " + i + ": ");
            for (Movie movie : movies.values()) {
                if (movie.getReleaseYear() == i) {
                    foundMovies = true;
                    System.out.println("- " + movie.getTitle() + " | " + movie.getRating() + " | " + movie.getGenre() + " | " + movie.getDuration());
                }
            }
            if (!foundMovies) {
                System.out.println("No movies found in th year " + i + ".");
            }
        }
    }

    public void addNewMovie(String title, int releaseYear, String genre, double rating, int duration, int directorId, List<Integer> actorIds) {
        int id = movies.size();
        movies.put(id, new Movie(id, title, releaseYear, genre, rating, duration, directorId, actorIds));
        System.out.println("\nMovie Added Successfully with id " + id + "!!");
    }

    public void updateMovieRating(int id, double rating) {
        boolean movieFound = false;

        for (Movie movie : movies.values()) {
            if (id == movie.getMovieId()) {
                movieFound = true;
                movie.updaterating(rating);
                System.out.println("Rating of " + movie.getTitle() + " with id " + movie.getMovieId() + " is updated!!");
            }
        }

        if (!movieFound) {
            System.out.println("\nMovie not found for the given id!!");
        }
    }

    public void deleteAMovie(int id) {
        if (movies.containsKey(id)) {
            movies.remove(id);
            System.out.println("Movie deleted successfully!!");
        } else {
            System.out.println("Movie not found for the given id!!");
        }
    }

    public void sortMoviesByYearAndDisplay15() {
        ArrayList<Movie> movieArrayList = new ArrayList<>(movies.values());

        movieArrayList.sort((m1, m2) -> Integer.compare(m1.getReleaseYear(), m2.getReleaseYear()));

        int limit = 15 > movies.size() ? movies.size() : 15;

        for (int i = 0; i < limit; i++) {
            Movie movie = movieArrayList.get(i);
            System.out.println("\nMovie " + (i + 1));
            System.out.println("Title: " + movie.getTitle());
            System.out.println("Release Year: " + movie.getReleaseYear());
            System.out.println("Genre: " + movie.getGenre());
            System.out.println("Rating: " + movie.getRating());
            System.out.println("Duration: " + movie.getDuration());
        }
    }

    public void getDirectorsWithMostMovies() {
        Map<Integer, Integer> dirMap = new HashMap<>();
        for (Movie movie : movies.values()) {
            dirMap.compute(movie.getDirectorId(), (k, v) -> (v == null) ? 1 : v + 1);
        }

        List<Map.Entry<Integer, Integer>> listOfDirectors = new ArrayList<>(dirMap.entrySet());

        listOfDirectors.sort((d1, d2) -> Integer.compare(d2.getValue(), d1.getValue()));

        int limit = Math.min(5, listOfDirectors.size());

        System.out.println("\nTop 5 Directors are:");
        for (int i = 0; i < limit; i++) {
            int currentDirId = listOfDirectors.get(i).getKey();
            Director currentDirector = directors.get(currentDirId);

            System.out.println("\nDirector " + (i + 1));
            System.out.println("Director ID:" + listOfDirectors.get(i).getKey());

            if (currentDirector == null) continue;

            System.out.println("Name: " + currentDirector.getName());
            System.out.println("Nationality: " + currentDirector.getNationality());
            System.out.println("Date Of Birth: " + currentDirector.getDateOfBirth());
            System.out.println("Number Of Movies: " + listOfDirectors.get(i).getValue());
        }
    }

    public void getTopActorByMostMovies() {
        Map<Integer, Integer> actorsMap = new HashMap<>();
        for (Movie movie : movies.values()) {
            for (int id : movie.getActorIds()) {
                actorsMap.compute(id, (k, v) -> (v == null) ? 1 : v + 1);
            }
        }

        ArrayList<Map.Entry<Integer, Integer>> actorsList = new ArrayList<>(actorsMap.entrySet());

        actorsList.sort((a1, a2) -> Integer.compare(a2.getValue(), a1.getValue()));

        int maxMovies = actorsList.getFirst().getValue();
        int i = 0;

        System.out.println("\nActor(s) with highest number movies(" + maxMovies + "):");
        while (maxMovies == actorsList.get(i).getValue()) {
            Actor currentActor = actors.get(actorsList.get(i).getKey());
            System.out.println("\nActor ID: " + currentActor.getActorId());
            System.out.println("Name: " + currentActor.getName());
            System.out.println("Nationality: " + currentActor.getNationality());
            System.out.println("Date Of Birth: " + currentActor.getDateOfBirth());
            i++;
        }
    }

    public void getYoungestActorAndMovies() {

        LocalDate referenceDate = LocalDate.of(2025, 2, 10);
        Actor youngestActor = null;

        for (Actor actor : actors.values()) {
            if (youngestActor == null ||
                    actor.getDateOfBirth().isAfter(youngestActor.getDateOfBirth())) {
                youngestActor = actor;
            }
        }

        int age = Period.between(
                youngestActor.getDateOfBirth(), referenceDate).getYears();

        System.out.println("\nYoungest Actor as of 10-02-2025:");
        System.out.println("Name: " + youngestActor.getName());
        System.out.println("Date Of Birth: " + youngestActor.getDateOfBirth());
        System.out.println("Nationality: " + youngestActor.getNationality());
        System.out.println("Age: " + age);

        System.out.println("\nMovies acted in:");

        boolean movieFound = false;
        for (Movie movie : movies.values()) {
            if (movie.getActorIds().contains(youngestActor.getActorId())) {
                movieFound = true;
                System.out.println("- " + movie.getTitle()
                        + " | Year: " + movie.getReleaseYear()
                        + " | Genre: " + movie.getGenre()
                        + " | Rating: " + movie.getRating());
            }
        }

        if (!movieFound) {
            System.out.println("No movies found for this actor.");
        }
    }
}
