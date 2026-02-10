package edu.uoc.uocycle.model.exceptions;

public class stationException extends Exception {
    //station
    public static final String INVALID_STATION_ID = "[ERROR] id station invalid.";
    public static final String INVALID_STATION_ADDRESS = "[ERROR] station address invalid.";
    public static final String INVALID_STATION_LATITUDE = "[ERROR] station latitude invalid.";
    public static final String INVALID_STATION_LONGITUDE = "[ERROR] station longitude invalid.";
    public static final String INVALID_STATION_MAX_CAPACITY = "[ERROR] station max capacity invalid.";
    public static final String STATION_ALREADY_EXIST = "[ERROR] station already exists.";
    public static final String STATION_NOT_FOUND = "[ERROR] station not found.";
    public static final String STATION_FULL = "[ERROR] station is full.";

    public stationException(String message) {
        super(message);
    }
}