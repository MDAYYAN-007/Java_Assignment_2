package model;

import java.time.LocalDate;

public class Actor {

    // Initializing basic variables present in actors database
    private int actorId;
    private String name;
    private LocalDate dateOfBirth;
    private String nationality;

    // Constructor
    public Actor(int actorId, String name, LocalDate dateOfBirth, String nationality) {
        this.actorId = actorId;
        this.name = name;
        this.dateOfBirth = dateOfBirth;
        this.nationality = nationality;
    }

    // Simple functions that can be used in the program to get basic details of that instance
    public int getActorId() { return actorId; }
    public String getName() { return name; }
    public LocalDate getDateOfBirth() { return dateOfBirth; }
    public String getNationality() { return nationality; }
}
