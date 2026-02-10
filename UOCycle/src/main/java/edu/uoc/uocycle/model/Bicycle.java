package edu.uoc.uocycle.model;

import java.time.LocalDate;
import edu.uoc.uocycle.model.exceptions.bicycleException;
// Clase abstracta que representa una bicicleta dentro de UOCycle
public abstract class Bicycle {
    private String id;
    private BikeStatus status;
    private double weight;
    private LocalDate registrationDate;
    private LocalDate lastMaintenanceDate;
    private Station currentStation;
// Constructor de la clase Bicycle
    protected Bicycle(String id, BikeStatus status, double weight, LocalDate registrationDate, LocalDate lastMaintenanceDate) throws bicycleException {
        if (id == null || id.trim().isEmpty()) {

            throw new bicycleException(bicycleException.INVALID_BICYCLE_ID);
        }
        if (status == null) {

            throw new bicycleException(bicycleException.INVALID_BICYCLE_STATUS);
        }
        if (weight <= 0) {

            throw new bicycleException(bicycleException.WEIGHT_GREATER_0);
        }

        if (registrationDate == null || registrationDate.isAfter(LocalDate.now())) {


            throw new bicycleException(bicycleException.INVALID_REGISTRATION_DATE);
        }

        if (lastMaintenanceDate != null && (lastMaintenanceDate.isBefore(registrationDate) || lastMaintenanceDate.isAfter(LocalDate.now()))) {

            throw new bicycleException(bicycleException.INVALID_MAINTENANCE_DATE);
        }

        this.id = id;this.status = status;this.weight = weight;this.registrationDate = registrationDate;
        this.lastMaintenanceDate = lastMaintenanceDate;
    }

//identificador de la bicicleta
    public String getId() {

        return id;
    }
// estado actual de la bicicleta
    public BikeStatus getStatus() {
        return status;

    }
    //cambia el estado de la bicicleta
    public void setStatus(BikeStatus status) {
        this.status = status;

    }
//peso de la bicicleta
    public double getWeight() {

        return weight;
    }
//fecha de registro de la bicicleta
    public LocalDate getRegistrationDate() {
        return registrationDate;
    }
//fecha del último mantenimiento
    public LocalDate getLastMaintenanceDate() {
        return lastMaintenanceDate;
    }
// si la bicicleta está disponible
    public boolean isAvailable() {
        return status == BikeStatus.AVAILABLE;

    }
// estación actual donde se encuentra la bicicleta
    public Station getCurrentStation() {
        return currentStation;

    }
//Asigna la estación actual de la bicicleta
    public void setCurrentStation(Station station) {
        this.currentStation = station;

    }
/* A la hora de pasar los test me lo ponia mal, decia que no lo leia bien, no coincidia el formato de texto, y me fallaban, entonces
he creado un formatEnum con StringBuilder, he sacado informacion de https://www.geeksforgeeks.org/java/stringbuilder-class-in-java-with-examples/*/
    protected String formatEnum(String value) {

        String[] parts = value.split("_");
        StringBuilder sb = new StringBuilder();

        for (String palabra : parts) {
            sb.append(palabra.charAt(0))
                    .append(palabra.substring(1).toLowerCase())
                    .append(" ");
        }
        return sb.toString().trim();
    }

    @Override
    public String toString() {
        String information;
        information = "{" + "\"id\":\"" + id + "\"," + "\"status\":\"" + formatEnum(status.name()) + "\"," + "\"weight\":" + weight +
                "," + "\"registrationDate\":\"" + registrationDate + "\"," + "\"lastMaintenanceDate\":" + (lastMaintenanceDate == null ? "null" : "\"" + lastMaintenanceDate + "\"");
        return information;
    }
}