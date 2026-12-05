package com.prachita.lld.problems.parkinglot.domain;

import java.util.UUID;

import com.prachita.lld.problems.parkinglot.enums.SlotType;

import java.util.List;
import java.util.ArrayList;

/**
 * ParkingSlot
 */
public class ParkingSlot {

    private UUID id;
    private SlotType slotType;
    private boolean isOccupied;
    private Integer floorNumber;

    public UUID getId() {return id;}
    public SlotType getSlotType() {return slotType;}
    public boolean getIsOccupied() {return isOccupied;}
    public Integer getFloorNumber() {return floorNumber;}

}