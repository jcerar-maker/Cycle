package edu.uoc.uocycle.model;

import edu.uoc.uocycle.model.exceptions.bicycleException;
import edu.uoc.uocycle.model.exceptions.stationException;
import edu.uoc.uocycle.model.exceptions.userException;
import java.time.Duration;
import java.time.LocalDateTime;
//Representa un trip realizado por un user
public class Trip {

    private final Bicycle bicycle;
    private final Station originStation;
    private Station destinationStation;
    private final LocalDateTime startTime;
    private LocalDateTime endTime;
//constructor principal del Trip
    public Trip(Bicycle bicycle, Station originStation, LocalDateTime startTime) throws Exception {
        if (bicycle == null) {
            throw new bicycleException(bicycleException.BICYCLE_NOT_FOUND);
        }
        if (originStation == null) {
            throw new bicycleException(stationException.STATION_NOT_FOUND);
        }
        if (startTime == null) {
            throw new bicycleException(userException.INVALID_START_TIME);
        }

        this.bicycle = bicycle;this.originStation = originStation;this.startTime = startTime;
        this.destinationStation = null;this.endTime = null;
    }
//Constructor alternativo que asigna automáticamente la hora actual como inicio
    public Trip(Bicycle bicycle, Station originStation) throws Exception {

        this(bicycle, originStation, LocalDateTime.now());
    }

//bicicleta utilizada en el viaje
    public Bicycle getBicycle() {

        return bicycle;
    }
//estación de origen del viaje
    public Station getOriginStation() {

        return originStation;
    }
//estación de destino del viaje
    public Station getDestinationStation() {

        return destinationStation;
    }
// fecha y hora de inicio del viaje
    public LocalDateTime getStartTime() {

        return startTime;
    }
//fecha y hora de finalización del viaje
    public LocalDateTime getEndTime() {

        return endTime;
    }
//si el viaje ha finalizado
    public boolean isCompleted() {

        return destinationStation != null && endTime != null;
    }

//Finaliza el viaje asignando la estación de destino y la fecha de finalización
    public void finishTrip(Station destinationStation, LocalDateTime endTime) throws Exception {
        if (destinationStation == null) {

            throw new stationException(stationException.STATION_NOT_FOUND);
        }
        if (endTime == null) {

            throw new userException(userException.INVALID_END_TIME);
        }
        if (isCompleted()) {

            throw new userException(userException.TRIP_COMPLETED);
        }
        if (endTime.isBefore(startTime)) {

            throw new userException(userException.END_BEFORE_START);
        }

        this.destinationStation = destinationStation;this.endTime = endTime;
    }

//duración del viaje en segundos
    public long getDurationInSeconds() {
        if (!isCompleted()) {
            return 0;
        }

        return Duration.between(startTime, endTime).getSeconds();
    }

    @Override
    public String toString() {
        String json = "{" + "\"bicycle\":" + bicycle.toString() + "," + "\"startStation\":" + originStation.toString()
                + "," + "\"startTime\":\"" + startTime + "\"";

        if (isCompleted()) {
            double rawDistance;
            rawDistance = originStation.distanceTo(destinationStation);
            double distance;
            distance = Math.round(rawDistance * 100.0) / 100.0;

            json += "," + "\"endStation\":" + destinationStation.toString() + "," + "\"endTime\":\"" + endTime + "\","
                    + "\"distance\":" + distance;
        } else {
            json += ",\"distance\":0.0";
        }

        json += "}";
        return json;
    }
    // para el json he buscado informacion en estas paginas web: https://www.baeldung.com/java-org-json , https://www.digitalocean.com/community/tutorials/java-json-example
}
