
package com.prachita.lld.problems.parkinglot.domain;

import com.prachita.lld.problems.parkinglot.enums.SlotType;

import java.util.UUID;
import lombok.Getter;
import lombok.Setter;
/**
 * Vehicle
 */

public class Vehicle {

    private UUID id;
    private String licensePlate;
    private SlotType vehicleType;

    public Vehicle(String licensePlate,SlotType vehicleType){
        this.licensePlate = licensePlate;
        this.vehicleType = vehicleType;
    }

    public UUID getId(){return id;}
    public String getLicensePlate(){return licensePlate;}
    public SlotType getVehicleType(){return vehicleType;}

}