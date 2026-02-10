package edu.uoc.uocycle.model;

import edu.uoc.uocycle.model.exceptions.userException;
import java.util.ArrayList;
import java.util.List;
//Representa a un usuario dentro de UOCycle
public class User {

    private final String username;
    private final List<Trip> trips;
    private Trip currentTrip;
//constructor de User
    public User(String username) throws userException {
        if (username == null || username.trim().isEmpty()) {

            throw new userException(userException.INVALID_USER);
        }
        this.username = username;this.trips = new ArrayList<>();

    }
// nombre de usuario
    public String getUsername() {

        return username;
    }
//si el usuario tiene un viaje en curso
    public boolean hasTripInProgress() {

        return currentTrip != null;
    }
//viaje actual en curso
    public Trip getCurrentTrip() {

        return currentTrip;
    }
//lista de viajes realizados por el usuario
    public List<Trip> getTrips() {

        return new ArrayList<>(trips);
    }
//nuevo viaje para el usuario
    public void startTrip(Trip trip) throws userException {
        if (trip == null) {

            throw new userException(userException.TRIP_NULL);
        }
        if (hasTripInProgress()) {

            throw new userException(userException.TRIP_PROGRESS);
        }

        this.currentTrip = trip;this.trips.add(trip);
    }
    //Finaliza el viaje actual del usuario
    public void endCurrentTrip() throws userException {
        if (!hasTripInProgress()) {
            throw new userException(userException.NO_TRIP);
        }

        this.currentTrip = null;
    }

}