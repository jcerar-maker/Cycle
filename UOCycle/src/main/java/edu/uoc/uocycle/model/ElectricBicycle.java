package edu.uoc.uocycle.model;

import java.time.LocalDate;
import edu.uoc.uocycle.model.exceptions.bicycleException;
//Representa una bicicleta eléctrica, extiende de la clase  Bicycle
public class ElectricBicycle extends Bicycle {

    private final double batteryCapacity;
    private final double batteryVoltage;
    private final double batteryCurrent;
    private final double motorPower;
    private final double motorMaxSpeed;
    private final boolean motorHasRegenerativeBraking;
// constructor de ElectricBicycle
    public ElectricBicycle(String id, BikeStatus status, double weight, LocalDate registrationDate, LocalDate lastMaintenanceDate,
                           double batteryCapacity, double batteryVoltage, double batteryCurrent, double motorPower, double motorMaxSpeed,
                           boolean motorHasRegenerativeBraking) throws bicycleException {


        super(id, status, weight, registrationDate, lastMaintenanceDate);

        if (batteryCapacity <= 0 || batteryVoltage <= 0 || batteryCurrent <= 0) {

            throw new bicycleException(bicycleException.INVALID_BATERY);
        }
        if (motorPower <= 0 || motorMaxSpeed <= 0) {

            throw new bicycleException(bicycleException.INVALID_MOTOR);
        }

        this.batteryCapacity = batteryCapacity;this.batteryVoltage = batteryVoltage;this.batteryCurrent = batteryCurrent;
        this.motorPower = motorPower;this.motorMaxSpeed = motorMaxSpeed;this.motorHasRegenerativeBraking = motorHasRegenerativeBraking;
    }
//capacidad de la batería
    public double getBatteryCapacity() {
        return batteryCapacity;

    }
// voltaje de la batería
    public double getBatteryVoltage() {
        return batteryVoltage;

    }
// corriente de la batería
    public double getBatteryCurrent() {
        return batteryCurrent;

    }
// potencia del motor
    public double getMotorPower() {
        return motorPower;

    }
//  velocidad máxima del motor
    public double getMotorMaxSpeed() {
        return motorMaxSpeed;

    }
// si el motor dispone de frenado regenerativo
    public boolean hasRegenerativeBraking() {
        return motorHasRegenerativeBraking;

    }
// autonomía de la bicicleta eléctrica
    public double getRange() {
        double total;
        total = batteryCapacity * batteryVoltage / 10.0;
        return total;
    }

    @Override
    public String toString() {
        String information;

        information = super.toString() + ",\"type\":\"ELECTRIC\"" + ",\"battery\":{" + "\"capacityWh\":" + (int) batteryCapacity + ","
                + "\"voltageV\":" + (int) batteryVoltage + "," + "\"currentAh\":" + batteryCurrent + "}"
                + ",\"motor\":{" + "\"power\":" + (int) motorPower + "," + "\"maxSpeed\":" + motorMaxSpeed + ","
                + "\"hasRegenerativeBraking\":" + motorHasRegenerativeBraking + "}" + "}";

        return information;
    }

}