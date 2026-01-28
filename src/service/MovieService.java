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

    // Loading Directors Dataset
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

    // Simple function to check the load of datasets
    public void printDataLoaded() {
        System.out.println("\nData loaded successfully");
        System.out.println("Movies count: " + movies.size());
        System.out.println("Actors count: " + actors.size());
        System.out.println("Directors count: " + directors.size());
    }

    // Feature 1
    // Getting movie information from id or title
    public void getMovieInfo(String input) {
        Movie movie = null;

        // Handling id and title separately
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

        // Printing movie data if movie is present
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

    // Feature 2
    // This function gets top 10 movies by rating
    public void getTopTenRatedMovies() {

        // Printing a message of there are no movies in dataset
        if (movies.isEmpty()) {
            System.out.println("No movies available.");
            return;
        }

        // Moving the movies to a list so that we can sort
        ArrayList<Movie> movieList = new ArrayList<>(movies.values());
        movieList.sort((m1, m2) -> (Double.compare(m2.getRating(), m1.getRating())));

        int limit = Math.min(10, movies.size());

        // Printing the top 10 movies data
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

    // Feature 3
    // This function prints all the movies matching the input genre
    public void getMoviesByGenre(String input) {

        // Printing a message of there are no movies in dataset
        if (movies.isEmpty()) {
            System.out.println("No movies available.");
            return;
        }

        boolean moviesFound = false;

        System.out.println("Movies in genre " + input + ": ");

        input = input.trim().toLowerCase();

        // Iterating through the movies and printing the movies matching the data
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

    // Feature 4
// This function returns all the movies of the particular director by taking name as input
    public void getMoviesByDirectorName(String name) {

        // Printing a message of there are no movies in dataset
        if (movies.isEmpty()) {
            System.out.println("No movies available.");
            return;
        }

        if (name == null || name.trim().isEmpty()) {
            System.out.println("Director name cannot be empty.");
            return;
        }

        name = name.toLowerCase().trim();

        List<Director> matchedDirectors = new ArrayList<>();

        // Checking if the director exits and getting id
        for (Director director : directors.values()) {
            if (director.getName().trim().toLowerCase().contains(name)) {
                matchedDirectors.add(director);
            }
        }

        // Printing a message if no directors are found
        if (matchedDirectors.isEmpty()) {
            System.out.println("No director found!!");
            return;
        }

        // Printing the movies of the director if present
        for (Director director : matchedDirectors) {

            boolean moviesFound = false;
            System.out.println("\nMovies directed by " + director.getName() + " are:");

            for (Movie movie : movies.values()) {
                if (movie.getDirectorId() == director.getDirectorId()) {
                    moviesFound = true;
                    System.out.println("- " + movie.getTitle() + " | "
                            + movie.getReleaseYear() + " | "
                            + movie.getRating() + " | "
                            + movie.getGenre() + " | "
                            + movie.getDuration());
                }
            }

            // Printing a message if no movies are found for that director
            if (!moviesFound) {
                System.out.println("No Movies Found!!");
            }
        }
    }

    // Feature 5
    // This function prints movies matching the input year
    public void getMoviesByReleaseYear(String input) {

        // Printing a message of there are no movies in dataset
        if (movies.isEmpty()) {
            System.out.println("No movies available.");
            return;
        }

        // Checking if the input is empty
        if (input == null || input.trim().isEmpty()) {
            System.out.println("Year cannot be empty.");
            return;
        }

        // Safe parsing the input to integer
        int year;
        try {
            year = Integer.parseInt(input.trim());
        } catch (NumberFormatException e) {
            System.out.println("Invalid year format. Please enter a valid number.");
            return;
        }

        boolean foundMovies = false;

        // Printing the movies matching the year
        System.out.println("Movies in the year " + year + ": ");
        for (Movie movie : movies.values()) {
            if (movie.getReleaseYear() == year) {
                foundMovies = true;
                System.out.println("- " + movie.getTitle()
                        + " | " + movie.getRating()
                        + " | " + movie.getGenre()
                        + " | " + movie.getDuration());
            }
        }

        // Printing a message if no movies are found
        if (!foundMovies) {
            System.out.println("No movies found in the year " + year + ".");
        }
    }

    // Feature 6
    // This function prints movies in the input years range
    public void getMoviesByReleaseYearRange(String range) {

        // Printing a message of there are no movies in dataset
        if (movies.isEmpty()) {
            System.out.println("No movies available.");
            return;
        }

        // CHecking if input is null
        if (range == null || range.trim().isEmpty()) {
            System.out.println("Year range cannot be empty.");
            return;
        }

        // Checking if input does not contain '-'
        if (!range.contains("-")) {
            System.out.println("Invalid range format. Please use format like 2010-2020.");
            return;
        }

        // Spliting the range into years
        String[] years = range.trim().split("-", 2);

        if (years.length < 2 || years[0].trim().isEmpty() || years[1].trim().isEmpty()) {
            System.out.println("Invalid range format. Please use format like 2010-2020.");
            return;
        }

        // Safe parsing the years
        int start, end;
        try {
            start = Integer.parseInt(years[0].trim());
            end = Integer.parseInt(years[1].trim());
        } catch (NumberFormatException e) {
            System.out.println("Invalid year value. Please enter numeric years only.");
            return;
        }

        // Swapping if necessary
        if (start > end) {
            int temp = start;
            start = end;
            end = temp;
        }

        // Searching for movies year-by-year and printing them
        for (int i = start; i <= end; i++) {
            boolean foundMovies = false;

            System.out.println("\nMovies in the year " + i + ": ");
            for (Movie movie : movies.values()) {
                if (movie.getReleaseYear() == i) {
                    foundMovies = true;
                    System.out.println("- " + movie.getTitle()
                            + " | " + movie.getRating()
                            + " | " + movie.getGenre()
                            + " | " + movie.getDuration());
                }
            }
            if (!foundMovies) {
                System.out.println("No movies found in th year " + i + ".");
            }
        }
    }

    // Feature 7
    // This function adds a new movie by taking the input from user to the in-memory of the code
    public void addNewMovie(String title, String releaseYear, String genre, String rating, String duration, String directorId, String actorInput) {

        // Checking if title is empty
        if (title == null || title.trim().isEmpty()) {
            System.out.println("Movie title cannot be empty.");
            return;
        }

        // Checking if genre is empty
        if (genre == null || genre.trim().isEmpty()) {
            System.out.println("Movie genre cannot be empty.");
            return;
        }

        // Safe parsing of release year
        int year;
        try {
            year = Integer.parseInt(releaseYear.trim());
        } catch (NumberFormatException e) {
            System.out.println("Invalid release year.");
            return;
        }

        // Safe parsing of rating
        double movieRating;
        try {
            movieRating = Double.parseDouble(rating.trim());
        } catch (NumberFormatException e) {
            System.out.println("Invalid rating value.");
            return;
        }

        // Validating movie rating
        if (movieRating < 0 || movieRating > 10) {
            System.out.println("Rating must be between 0 and 10.");
            return;
        }

        // Safe parsing movie duration
        int movieDuration;
        try {
            movieDuration = Integer.parseInt(duration.trim());
        } catch (NumberFormatException e) {
            System.out.println("Invalid duration value.");
            return;
        }

        // Safe parsing director Id
        int dirId;
        try {
            dirId = Integer.parseInt(directorId.trim());
        } catch (NumberFormatException e) {
            System.out.println("Invalid director ID.");
            return;
        }

        // Checking if actors list is empty
        if (actorInput == null || actorInput.trim().isEmpty()) {
            System.out.println("Actor list cannot be empty.");
            return;
        }

        // Adding actors as an array by safe parsing
        List<Integer> actorIds = new ArrayList<>();
        try {
            for (String id : actorInput.split(",")) {
                int actorId = Integer.parseInt(id.trim());
                if (!actors.containsKey(actorId)) {
                    System.out.println("Actor ID not found: " + actorId);
                    return;
                }
                actorIds.add(actorId);
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid actor ID format.");
            return;
        }

        int id = movies.size();

        movies.put(id, new Movie(id, title.trim(), year, genre.trim(), movieRating, movieDuration, dirId, actorIds));

        System.out.println("\nMovie Added Successfully with id " + id + "!!");
    }


    // Feature 8
    // This function updates rating of an existing movie by taking movie id and new rating as input
    public void updateMovieRating(String movieIdInput, String ratingInput) {

        // Checking id movie dataset is empty
        if (movies.isEmpty()) {
            System.out.println("No movies available.");
            return;
        }

        // Safe parsing movieId
        int movieId;
        try {
            movieId = Integer.parseInt(movieIdInput.trim());
        } catch (NumberFormatException e) {
            System.out.println("Invalid movie ID.");
            return;
        }

        // Checking if movie exists
        Movie movie = movies.get(movieId);
        if (movie == null) {
            System.out.println("Movie not found for the given ID.");
            return;
        }

        // Safe parsing new rating
        double newRating;
        try {
            newRating = Double.parseDouble(ratingInput.trim());
        } catch (NumberFormatException e) {
            System.out.println("Invalid rating value.");
            return;
        }

        // Validating new rating
        if (newRating < 0 || newRating > 10) {
            System.out.println("Rating must be between 0 and 10.");
            return;
        }

        // Calling function to update rating
        movie.updaterating(newRating);

        System.out.println("Rating updated successfully!");
        System.out.println("Movie: " + movie.getTitle());
        System.out.println("New Rating: " + movie.getRating());
    }


    // Feature 9
    // This function deletes the movie from in-memory data by taking movie id as input from user
    public void deleteAMovie(String movieIdInput) {

        // Checking if movie Id is empty
        if (movies.isEmpty()) {
            System.out.println("No movies available.");
            return;
        }

        // Safe parsing of movie Id
        int movieId;
        try {
            movieId = Integer.parseInt(movieIdInput.trim());
        } catch (NumberFormatException e) {
            System.out.println("Invalid movie ID.");
            return;
        }

        // removing movie and printing data
        Movie removedMovie = movies.remove(movieId);

        if (removedMovie == null) {
            System.out.println("Movie not found for the given ID.");
        } else {
            System.out.println("Movie deleted successfully!");
            System.out.println("Deleted Movie: " + removedMovie.getTitle());
        }
    }


    // Feature 10
    // Sort and display 15 movies by release year
    public void sortMoviesByYearAndDisplay15() {

        // Checking if movies dataset is empty
        if (movies.isEmpty()) {
            System.out.println("No movies available.");
            return;
        }

        List<Movie> movieList = new ArrayList<>(movies.values());

        // Sorting movies by release year
        movieList.sort((m1, m2) -> Integer.compare(m1.getReleaseYear(), m2.getReleaseYear()));

        int limit = Math.min(15, movieList.size());

        System.out.println("\nMovies sorted by release year:");

        for (int i = 0; i < limit; i++) {
            Movie movie = movieList.get(i);
            System.out.println(
                    (i + 1) + ". " + movie.getTitle()
                            + " | Year: " + movie.getReleaseYear()
                            + " | Genre: " + movie.getGenre()
                            + " | Rating: " + movie.getRating()
                            + " | Duration: " + movie.getDuration()
            );
        }
    }


    // Feature 11
    // This function prints top 5 directors with most movies
    public void getDirectorsWithMostMovies() {

        // Checking if movies dataset is empty
        if (movies.isEmpty()) {
            System.out.println("No movies available.");
            return;
        }

        // Checking if the directors dataset is empty
        if (directors.isEmpty()) {
            System.out.println("No directors available.");
            return;
        }


        Map<Integer, Integer> directorMovieCount = new HashMap<>();

        // Count movies per director
        for (Movie movie : movies.values()) {
            directorMovieCount.compute(movie.getDirectorId(), (k, v) -> (v == null) ? 1 : v + 1);
        }

        if (directorMovieCount.isEmpty()) {
            System.out.println("No director data found.");
            return;
        }

        List<Map.Entry<Integer, Integer>> directorList = new ArrayList<>(directorMovieCount.entrySet());

        // Sort by number of movies (descending)
        directorList.sort((a, b) -> b.getValue() - a.getValue());

        int limit = Math.min(5, directorList.size());

        System.out.println("\nTop " + limit + " Directors with Most Movies:");

        for (int i = 0; i < limit; i++) {
            int directorId = directorList.get(i).getKey();
            int movieCount = directorList.get(i).getValue();

            Director director = directors.get(directorId);
            if (director == null) continue;

            System.out.println("\nDirector " + (i + 1));
            System.out.println("Name: " + director.getName());
            System.out.println("Nationality: " + director.getNationality());
            System.out.println("Date Of Birth: " + director.getDateOfBirth());
            System.out.println("Number of Movies: " + movieCount);
        }
    }

    // Feature 12
    // Getting the actor or actors with most movies
    public void getTopActorByMostMovies() {

        // Checking if dataset is empty
        if (movies.isEmpty()) {
            System.out.println("No movies available.");
            return;
        }

        // Checking if actors dataset is empty
        if (actors.isEmpty()) {
            System.out.println("No actors available.");
            return;
        }

        // Map to store actor id and their movie count
        Map<Integer, Integer> actorsMap = new HashMap<>();

        for (Movie movie : movies.values()) {
            for (int id : movie.getActorIds()) {
                actorsMap.put(id, actorsMap.getOrDefault(id, 0) + 1);
            }
        }

        if (actorsMap.isEmpty()) {
            System.out.println("No actor data found.");
            return;
        }

        // List to sort actors based on their movies
        ArrayList<Map.Entry<Integer, Integer>> actorsList = new ArrayList<>(actorsMap.entrySet());

        actorsList.sort((a1, a2) -> a2.getValue() - a1.getValue());

        int maxMovies = actorsList.get(0).getValue();
        int i = 0;

        System.out.println("\nActor(s) with highest number of movies (" + maxMovies + "):");

        while (i < actorsList.size() && actorsList.get(i).getValue() == maxMovies) {
            Actor currentActor = actors.get(actorsList.get(i).getKey());

            if (currentActor != null) {
                System.out.println("\nActor ID: " + currentActor.getActorId());
                System.out.println("Name: " + currentActor.getName());
                System.out.println("Nationality: " + currentActor.getNationality());
                System.out.println("Date Of Birth: " + currentActor.getDateOfBirth());
            }

            i++;
        }
    }

    // Feature 13
    // This function returns the youngest actor as of 10-02-2026
    public void getYoungestActorAndMovies() {

        // Checking if movies dataset is empty
        if (actors.isEmpty()) {
            System.out.println("No actors available.");
            return;
        }

        // Checking if actors dataset is empty
        if (movies.isEmpty()) {
            System.out.println("No movies available.");
            return;
        }

        // Getting the youngest actor
        LocalDate referenceDate = LocalDate.of(2025, 2, 10);
        Actor youngestActor = null;

        for (Actor actor : actors.values()) {
            if (actor.getDateOfBirth() == null) continue;

            if (youngestActor == null ||
                    actor.getDateOfBirth().isAfter(youngestActor.getDateOfBirth())) {
                youngestActor = actor;
            }
        }

        if (youngestActor == null) {
            System.out.println("Could not determine youngest actor.");
            return;
        }

        // Printing the youngest actor data
        int age = Period.between(youngestActor.getDateOfBirth(), referenceDate).getYears();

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
