package edu.uoc.uocycle.model;


import edu.uoc.uocycle.model.exceptions.stationException;
import edu.uoc.uocycle.model.exceptions.bicycleException;
import java.util.ArrayList;
import java.util.List;
//representa una estación de bicicletas dentro de UOCycle
public class Station {
    private final String id;
    private final double latitude;
    private final double longitude;
    private final String address;
    private final int maxCapacity;
    private final List<Bicycle> bicycles;
//constructor de la clase station
    public Station(String id, double latitude, double longitude, String address, int maxCapacity) throws stationException {

        if (id == null || id.trim().isEmpty()){

            throw new stationException(stationException.INVALID_STATION_ID);
        }
        if (latitude < -90.0 || latitude > 90.0) {

            throw new stationException(stationException.INVALID_STATION_LATITUDE);
        }
        if (longitude < -180.0 || longitude > 180.0) {

            throw new stationException(stationException.INVALID_STATION_LONGITUDE);
        }
        if (address == null || address.trim().isEmpty()) {

            throw new stationException(stationException.INVALID_STATION_ADDRESS);
        }
        if (maxCapacity <= 0) {

            throw new stationException(stationException.INVALID_STATION_MAX_CAPACITY);
        }

        this.id = id;this.latitude = latitude;this.longitude = longitude;this.address = address;this.maxCapacity = maxCapacity;
        this.bicycles = new ArrayList<>();
    }
//identificador de la estación
    public String getId() {
        return id;
    }
//latitud de la estación
    public double getLatitude() {
        return latitude;

    }
//longitud de la estación
    public double getLongitude() {
        return longitude;
    }
//dirección de la estación
    public String getAddress() {
        return address;

    }
//capacidad máxima de la estación
    public int getMaxCapacity() {
        return maxCapacity;

    }
//si la estación dispone de espacio para más bicicletas
    public boolean hasSpace() {
        return bicycles.size() < maxCapacity;
    }
//número actual de bicicletas en la estación
    public int getCurrentOccupancy() {
        return bicycles.size();

    }
//copia de la lista de bicicletas de la estación
    public List<Bicycle> getBicycles() {
        return new ArrayList<>(bicycles);
    }
//la lista de bicicletas disponibles en la estación
    public List<Bicycle> getAvailableBicycles() {
        List<Bicycle> available = new ArrayList<>();
        for (Bicycle bici : bicycles) {
            if (bici.isAvailable()) {
                available.add(bici);
            }
        }
        return available;
    }
//añade una bicicleta a la estación
    public void addBicycle(Bicycle bicycle) throws Exception {
        if (bicycle == null) {

            throw new bicycleException(bicycleException.BICYCLE_NULL);
        }
        if (!hasSpace()) {

            throw new stationException(stationException.STATION_FULL);
        }


        bicycles.add(bicycle);bicycle.setCurrentStation(this);
    }
//elimina una bicicleta de la estación
    public void removeBicycle(Bicycle bicycle) throws Exception {
        if (bicycle == null) {
            throw new bicycleException(bicycleException.BICYCLE_NULL);
        }

        if (!bicycles.remove(bicycle)) {
            throw new bicycleException(bicycleException.BICYCLE_NOT_STATION);
        }


        bicycle.setCurrentStation(null);
    }

//distancia en kilómetros entre esta estación y otra
    public double distanceTo(Station other) {
        if (other == null) {

            return Double.MAX_VALUE;
        }

        double earthRadius;
        earthRadius = 6371;
        double dLatitude;
        dLatitude = Math.toRadians(other.latitude - this.latitude);
        double dLongitude;
        dLongitude = Math.toRadians(other.longitude - this.longitude);
        double a;
        a = Math.sin(dLatitude / 2) * Math.sin(dLatitude / 2) + Math.cos(Math.toRadians(this.latitude)) * Math.cos(Math.toRadians(other.latitude)) *
                Math.sin(dLongitude / 2) * Math.sin(dLongitude / 2);
        double b;
        b = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));
        double totalDistance;
        totalDistance = earthRadius * b;

        return totalDistance;
    }

    @Override
    public String toString() {
        String information;
        information = "{" + "\"id\":\"" + id + "\"," + "\"location\":{" + "\"latitude\":" + latitude + "," + "\"longitude\":" + longitude + "," +
                "\"address\":\"" + address + "\"" + "}," + "\"MAX_CAPACITY\":" + maxCapacity + "}";
        return information;
    }
}