package model;

import java.time.LocalDate;

public class Director {

    // Initialized basic variables for the directors dataset
    private int directorId;
    private String name;
    private LocalDate dateOfBirth;
    private String nationality;

    // Constructor
    public Director(int directorId, String name, LocalDate dateOfBirth, String nationality) {
        this.directorId = directorId;
        this.name = name;
        this.dateOfBirth = dateOfBirth;
        this.nationality = nationality;
    }

    // Basic functions for director data fetching
    public int getDirectorId() { return directorId; }
    public String getName() { return name; }
    public LocalDate getDateOfBirth() { return dateOfBirth; }
    public String getNationality() { return nationality; }
}
