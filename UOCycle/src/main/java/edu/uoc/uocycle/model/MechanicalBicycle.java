package edu.uoc.uocycle.model;

import java.time.LocalDate;
import edu.uoc.uocycle.model.exceptions.bicycleException;
//Representa una bicicleta mecánica que extiende de Bicycle
public class MechanicalBicycle extends Bicycle {

    private int gearCount;
    private GearType gearType;
    private boolean hasBasket;
//constructor de MechanicalBicycle
    public MechanicalBicycle(String id, BikeStatus status, double weight, LocalDate registrationDate, LocalDate lastMaintenanceDate,
                             int gearCount, GearType gearType, boolean hasBasket) throws bicycleException {

        super(id, status, weight, registrationDate, lastMaintenanceDate);

        if (gearCount <= 0) {
            throw new bicycleException(bicycleException.MECHANICAL_BICYCLE_ONE_GEAR);
        }


        this.gearCount = gearCount;this.gearType = gearType;this.hasBasket = hasBasket;
    }
    // número de marchas de la bicicleta
    public int getGearCount() {
        return gearCount;

    }
    // tipo de sistema de marchas
    public GearType getGearType() {
        return gearType;

    }
//si la bicicleta dispone de cesta
    public boolean hasBasket() {
        return hasBasket;

    }

    @Override
    public String toString() {
        String information;

        information = super.toString() + ",\"type\":\"MECHANICAL\"" + ",\"mechanical\":{" + "\"gearCount\":" + gearCount + ","
                + "\"gearType\":\"" + formatEnum(gearType.name()) + "\"," + "\"hasBasket\":" + hasBasket + "}}";

        return information;
    }



}