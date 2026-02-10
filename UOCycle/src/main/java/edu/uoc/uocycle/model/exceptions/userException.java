package edu.uoc.uocycle.model.exceptions;

public class userException extends Exception {
    public static final String INVALID_USER = "[ERROR] Invalid user name.";
    public static final String TRIP_NULL = "[ERROR] Invalid user name.";
    public static final String USER_NOT_LOGGED = "[ERROR] User not logged in.";
    public static final String USER_HAS_TRIP = "[ERROR] User already has a trip in progress.";
    public static final String NO_TRIP = "[ERROR] No trip in progress.";
    public static final String INVALID_START_TIME = "[ERROR] Start time is null.";
    public static final String INVALID_END_TIME = "[ERROR] End time is null.";
    public static final String TRIP_COMPLETED = "[ERROR] Trip already completed.";
    public static final String END_BEFORE_START = "[ERROR] End time cannot be before start time.";
    public static final String TRIP_PROGRESS = "[ERROR] Trip already in progress.";

    public userException(String message) {
        super(message);
    }
}
