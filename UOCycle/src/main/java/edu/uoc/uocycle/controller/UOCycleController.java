package edu.uoc.uocycle.controller;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.*;
import edu.uoc.uocycle.model.*;
import edu.uoc.uocycle.model.exceptions.bicycleException;
import edu.uoc.uocycle.model.exceptions.stationException;
import edu.uoc.uocycle.model.exceptions.userException;

import java.time.LocalDateTime;

public class UOCycleController {

    //TODO: declare the attributes here
    private Map<String, Station> stations;
    private Map<String, Bicycle> bicycles;
    private User user;

    /**
     * Constructor
     * Initializes the attributes and loads the data from the files
     * @param stationsFilePath Path to the stations data file
     * @param bicyclesFilePath Path to the bicycles data file
     * @param bicyclesStationOriginFilePath Path to the bicycles-station origin data file
     * @throws Exception If an error occurs while loading the data
     */
    public UOCycleController(String stationsFilePath, String bicyclesFilePath, String bicyclesStationOriginFilePath) throws Exception {
        //TODO

        this.stations = new LinkedHashMap<>();

        this.bicycles = new HashMap<>();

        this.user = null;

        loadStations(stationsFilePath);loadBicycles(bicyclesFilePath, bicyclesStationOriginFilePath);
    }

    /**
     * Reads a table from a file
     * @param filename Name of the file to read
     * @param expectedParts Expected number of parts per line (0 for any)
     * @return List of string arrays, each array representing a line split by '|'
     */
    private List<String[]> readTable(String filename, int expectedParts) {
        List<String[]> rows = new ArrayList<>();
        String path = "/data/" + filename;

        InputStream is = getClass().getResourceAsStream(path);
        if (is == null) {
            System.out.println("the archive is not found: " + path);
            return rows;
        }

        try {
            BufferedReader br = new BufferedReader(new InputStreamReader(is));
            String line;
            int lineNo;
            lineNo = 0;

            while ((line = br.readLine()) != null) {
                lineNo++;
                line = line.trim();

                if (line.isEmpty() || line.startsWith("#")) {
                    continue;
                }
                String[] parts = line.split("\\|");

                if (expectedParts > 0 && parts.length != expectedParts) {
                    System.out.println("incorrect line " + filename + " (line " + lineNo + "): " + line);
                    continue;
                }


                for (int i = 0; i < parts.length; i++) {
                    parts[i] = parts[i].trim();
                }

                rows.add(parts);
            }

            br.close();

        } catch (Exception exception) {
            System.out.println("Error reading " + path + ": " + exception.getMessage());
        }

        return rows;
    }


    /**
     * Loads stations from file
     * @param filename Name of the file containing station data
     * @throws Exception If an error occurs while loading stations
     */
    private void loadStations(String filename) throws Exception {

        for (String[] parts : readTable(filename, 5)) {
            String id = parts[0];
            double latitude;
            latitude = Double.parseDouble(parts[1]);
            double longitude;
            longitude = Double.parseDouble(parts[2]);
            String address = parts[3];
            int maxCapacity;
            maxCapacity = Integer.parseInt(parts[4]);
            addStation(id, latitude, longitude, address, maxCapacity);
        }
    }

    /**
     * Loads bicycles from files
     * @param bicyclesFilePath Path to the bicycles data file
     * @param bicyclesStationOriginFilePath Path to the bicycles-station origin data file
     * @throws Exception If an error occurs while loading bicycles
     */
    private void loadBicycles(String bicyclesFilePath, String bicyclesStationOriginFilePath) throws Exception {

        for (String[] parts : readTable(bicyclesFilePath, 2)) {
            addBicycle(parts[0], parts[1]);
        }

        for (String[] parts : readTable(bicyclesStationOriginFilePath, 2)) {

            addBicycleToStation(parts[0], parts[1]);
        }
    }

    /**
     * Adds a station to the list
     * @param id Station ID
     * @param latitude Station location latitude
     * @param longitude Station location longitude
     * @param address Station location address
     * @param maxCapacity Station maximum capacity
     * @throws Exception If an error occurs while creating the station or adding it to the list
     */
    public void addStation(String id, double latitude, double longitude, String address, int maxCapacity) throws Exception {
        //TODO

        if (id == null || id.trim().isEmpty()) {

            throw new stationException(stationException.INVALID_STATION_ID);
        }

        if (address == null || address.trim().isEmpty()) {
            throw new stationException(stationException.INVALID_STATION_ADDRESS);
        }

        if (latitude < -90.0 || latitude > 90.0) {

            throw new stationException(stationException.INVALID_STATION_LATITUDE);
        }

        if (longitude < -180.0 || longitude > 180.0) {

            throw new stationException(stationException.INVALID_STATION_LONGITUDE);
        }

        if (maxCapacity <= 0) {
            throw new stationException(stationException.INVALID_STATION_MAX_CAPACITY);
        }

        if (stations.containsKey(id)) {

            throw new stationException(stationException.STATION_ALREADY_EXIST);
        }

        Station station = new Station(id, latitude, longitude, address, maxCapacity);
        stations.put(id, station);

    }

    /**
     * Adds a bicycle to the hashtable
     * @param type Type of bicycle (MECHANICAL or ELECTRICAL)
     * @param args Arguments for the bicycle constructor
     * @throws Exception If an error occurs while creating the bicycle or adding it to the hashtable
     */
    public void addBicycle(String type, String args) throws Exception {
        //TODO
        if (type == null || type.trim().isEmpty()) {

            throw new bicycleException(bicycleException.INVALID_BICYCLE_TYPE);
        }
        if (args == null || args.trim().isEmpty()) {

            throw new bicycleException(bicycleException.INVALID_BICYCLE_ARGUMENTS);
        }

        String[] parts = args.split(",");
        Bicycle bicycle;

        try {

            String id;
            id = parts[0].trim();
            BikeStatus status = BikeStatus.valueOf(parts[1].trim());
            double weight;
            weight = Double.parseDouble(parts[2].trim());


            java.time.LocalDate regDate;
            regDate = java.time.LocalDate.parse(parts[3].trim());

            java.time.LocalDate maintDate;
            maintDate = java.time.LocalDate.parse(parts[4].trim());

            if (type.equals("MECHANICAL")) {

                int gears;
                gears = Integer.parseInt(parts[5].trim());
                GearType gearType = GearType.valueOf(parts[6].trim());
                boolean hasBasket;
                hasBasket = Boolean.parseBoolean(parts[7].trim());

                bicycle = new MechanicalBicycle(id, status, weight, regDate, maintDate, gears, gearType, hasBasket);

            } else if (type.equals("ELECTRICAL")) {

                double batteryCapacity;
                batteryCapacity = Double.parseDouble(parts[5].trim());

                double batteryVoltage;
                batteryVoltage = Double.parseDouble(parts[6].trim());

                double batteryCurrent;
                batteryCurrent = Double.parseDouble(parts[7].trim());

                double motorPower;
                motorPower = Double.parseDouble(parts[8].trim());

                double maxSpeed;
                maxSpeed = Double.parseDouble(parts[9].trim());

                boolean regen;
                regen = Boolean.parseBoolean(parts[10].trim());

                bicycle = new ElectricBicycle(id, status, weight, regDate, maintDate,
                        batteryCapacity, batteryVoltage, batteryCurrent, motorPower, maxSpeed, regen);

            } else {
                throw new bicycleException(bicycleException.UNKNOWN_BICYCLE_TYPE);
            }

            if (bicycles.containsKey(bicycle.getId())) {
                throw new bicycleException(bicycleException.DUPLICATED_BICYCLE_ID);
            }



            bicycles.put(bicycle.getId(), bicycle);

        } catch (Exception exception) {
            if (exception.getClass() == bicycleException.class) throw exception;
            throw new bicycleException(bicycleException.ERROR_CREATING_BICYCLE + exception.getMessage());
        }
    }


    /**
     * Adds a bicycle to a station
     * @param bicycleId ID of the bicycle to add
     * @param stationId ID of the station to which the bicycle will be added
     * @throws Exception If the bicycle or station is not found, or if an error occurs while adding the bicycle to the station
     */
    public void addBicycleToStation(String bicycleId, String stationId) throws Exception {
        //TODO
        Bicycle bicycle = bicycles.get(bicycleId);
        Station station = stations.get(stationId);

        if (bicycle == null) {
            throw new bicycleException(bicycleException.BICYCLE_NULL);
        }
        if (station == null) {
            throw new stationException(stationException.STATION_NOT_FOUND);

        }

        if (!station.hasSpace()) {
            throw new stationException(stationException.STATION_FULL);
        }

        if (bicycle.getCurrentStation() != null) {

            throw new bicycleException(bicycleException.BICYCLE_ASSIGNED_STATION);
        }

       station.addBicycle(bicycle);
        bicycle.setCurrentStation(station);

    }

    /**
     * Returns the list of stations as an array
     * @return Array of stations
     */
    public Object[] getStations() {
        //TODO
        return stations.values().toArray();
    }

    /**
     * Returns the list of bicycles as an array
     * @return Array of bicycles
     */
    public Object[] getBicycles() {
        //TODO
        return bicycles.values().toArray();
    }

    /**
     * Returns the bicycles of a station as an array
     * @return Array of bicycles in the specified station
     * @throws Exception If the station is not found
     */
    public Object[] getBicyclesByStation(String stationId) throws Exception {
        //TODO
        Station station = stations.get(stationId);
        if (station == null) {
            throw new stationException(stationException.STATION_NOT_FOUND);

        }
        return station.getBicycles().toArray();
    }

    /**
     * Creates a new user
     * @param userName Name of the user
     * @throws Exception If an error occurs while creating the user
     */
    public void createUser(String userName) throws Exception {
        //TODO
        if (userName == null || userName.trim().isEmpty()) {

            throw new userException(userException.INVALID_USER);
        }
        user = new User(userName);
    }

    /**
     * Returns the current username
     * @return Current username
     */
    public String getUserName() {
        //TODO
        if (user == null) {
            return null;
        }
        return user.getUsername();
    }


    /**
     * Starts a trip by selecting the start station and bicycle
     * @param stationId The ID of the start station
     * @param bicycleId The ID of the selected bicycle
     * @throws Exception If the station or user is not found, or if an error occurs while starting the trip
     */
    public void startTrip(String stationId, String bicycleId) throws Exception {
        //TODO

        if (this.user == null) {
            throw new userException(userException.USER_NOT_LOGGED);
        }
        if (this.user.hasTripInProgress()) {
            throw new userException(userException.USER_HAS_TRIP);
        }

        Station station = stations.get(stationId);
        if (station == null){
            throw new stationException(stationException.STATION_NOT_FOUND);
        }

        Bicycle bicycle = bicycles.get(bicycleId);
        if (bicycle == null) {

            throw new bicycleException(bicycleException.BICYCLE_NOT_FOUND);
        }
        Station current = bicycle.getCurrentStation();
        if (current == null || !current.getId().equals(stationId)) {
            throw new bicycleException(bicycleException.BICYCLE_NOT_STATION);
        }

        if (!bicycle.isAvailable()) {

            throw new bicycleException(bicycleException.BICYCLE_NOT_AVAILABLE);
        }


        station.removeBicycle(bicycle); bicycle.setCurrentStation(null);


        Trip trip = new Trip(bicycle, station, LocalDateTime.now());
        this.user.startTrip(trip);
    }
    /**
     * Ends the current trip by selecting the end station
     * @param stationId The ID of the end station
     * @return A JSON string with the trip summary
     * @throws Exception If the station or user is not found, or if an error occurs while ending the trip
     */
    public String endTrip(String stationId) throws Exception {
        //TODO

        if (this.user == null) {

            throw new userException(userException.USER_NOT_LOGGED);
        }
        if (!this.user.hasTripInProgress()) {

            throw new userException(userException.NO_TRIP);
        }

        Station endStation = stations.get(stationId);
        if (endStation == null) {
            throw new stationException(stationException.STATION_NOT_FOUND);
        }

        if (!endStation.hasSpace()){

            throw new stationException(stationException.STATION_FULL);
        }

        Trip currentTrip = this.user.getCurrentTrip();
        Bicycle bicycle = currentTrip.getBicycle();

        currentTrip.finishTrip(endStation, LocalDateTime.now());

        endStation.addBicycle(bicycle);

        bicycle.setCurrentStation(endStation);bicycle.setStatus(BikeStatus.AVAILABLE);


        this.user.endCurrentTrip();
        return currentTrip.toString();
    }

    /**
     * Checks if a trip has been started
     * @return True if a trip has been started, otherwise false
     */
    public boolean isTripStarted() {
        //TODO
        if (user == null) {
            return false;
        }
        return user.hasTripInProgress();
    }


    /**
     * Returns the current trip of the user as a JSON string
     * @return Current trip in JSON format
     */
    public String getCurrentTrip() {
        //TODO
        if (user != null && user.hasTripInProgress()) {
            return user.getCurrentTrip().toString();
        }
        return null;
    }

    /**
     * Returns the trips of the current user as an array of strings
     * @return Array of trips in JSON format
     */
    public String[] getTrips() {
        //TODO
        if (user == null) {
            return new String[0];
        }

        List<Trip> tripList = user.getTrips();

        String[] tripStrings = new String[tripList.size()];

        for (int i = 0; i < tripList.size(); i++) {

            tripStrings[i] = tripList.get(i).toString();
        }

        return tripStrings;
    }

}
