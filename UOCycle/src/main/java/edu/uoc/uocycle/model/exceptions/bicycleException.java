package edu.uoc.uocycle.model.exceptions;

public class bicycleException extends Exception {
    public static final String INVALID_BICYCLE_ID = "[ERROR] Invalid bicycle id.";
    public static final String INVALID_BICYCLE_STATUS = "[ERROR] Invalid bicycle status.";
    public static final String WEIGHT_GREATER_0 = "[ERROR] Weight must be greater than 0.";
    public static final String INVALID_REGISTRATION_DATE = "[ERROR] Invalid registration date.";
    public static final String INVALID_MAINTENANCE_DATE = "[ERROR] Invalid maintenance date.";
    public static final String INVALID_BATERY = "[ERROR] Invalid battery values.";
    public static final String MECHANICAL_BICYCLE_ONE_GEAR = "[ERROR] Mechanical bicycle must have at least one gear.";
    public static final String INVALID_MOTOR = "[ERROR] Invalid motor values.";
    public static final String UNKNOWN_BICYCLE_TYPE = "[ERROR] Unknown bicycle type.";
    public static final String DUPLICATED_BICYCLE_ID = "[ERROR] Duplicated bicycle id.";
    public static final String INVALID_BICYCLE_TYPE = "[ERROR] Invalid bicycle type.";
    public static final String INVALID_BICYCLE_ARGUMENTS = "[ERROR] Invalid bicycle arguments.";
    public static final String ERROR_CREATING_BICYCLE = "[ERROR] Error creating bicycle:.";
    public static final String BICYCLE_NOT_FOUND = "[ERROR] Bicycle not found.";
    public static final String BICYCLE_ASSIGNED_STATION = "[ERROR] Bicycle already assigned to a station.";
    public static final String BICYCLE_NOT_STATION = "[ERROR] Bicycle is not at the station.";
    public static final String BICYCLE_NOT_AVAILABLE = "[ERROR] Bicycle is not available.";
    public static final String BICYCLE_NULL = "[ERROR] Bicycle is null.";
    public bicycleException(String message) {
        super(message);
    }
}
