package model;

import java.util.List;

public class Movie {

    // Initializing all variables present in the dataset
    private int movieId;
    private String title;
    private int releaseYear;
    private String genre;
    private double rating;
    private int duration;
    private int directorId;
    private List<Integer> actorIds;

    // Contructor
    public Movie(int movieId, String title, int releaseYear, String genre,
                 double rating, int duration, int directorId, List<Integer> actorIds) {
        this.movieId = movieId;
        this.title = title;
        this.releaseYear = releaseYear;
        this.genre = genre;
        this.rating = rating;
        this.duration = duration;
        this.directorId = directorId;
        this.actorIds = actorIds;
    }

    // Simple functions that can be used in the program to get basic details of that instance
    public int getMovieId() { return movieId; }
    public String getTitle() { return title; }
    public int getReleaseYear() { return releaseYear; }
    public String getGenre() { return genre; }
    public double getRating() { return rating; }
    public int getDuration() { return duration; }
    public int getDirectorId() { return directorId; }
    public List<Integer> getActorIds() { return actorIds; }

    public void updaterating(double newRating){
        this.rating = newRating;
    }
}
