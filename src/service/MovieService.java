package service;

import model.*;
import util.CSVReaderUtil;

import java.time.LocalDate;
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

            String[] parts = line.split(",",8);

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
}
