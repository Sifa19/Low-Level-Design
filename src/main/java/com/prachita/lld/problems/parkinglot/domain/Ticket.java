
package com.prachita.lld.problems.parkinglot.domain;

import java.time.LocalTime;
import java.util.UUID;

/**
 * Ticket
 */
public class Ticket {

    private UUID id;
    private UUID vehicleId;
    private UUID slotId;
    private LocalTime entryTime;
    private boolean isActive;

    public Ticket(UUID vehicleId, UUID slotId){
        this.vehicleId = vehicleId;
        this.slotId = slotId;
        this.entryTime = LocalTime.now();
        this.isActive = true;
    }

    public UUID getId(){ return id;}
    public UUID getVehicleId(){ return vehicleId;}
    public UUID getSlotId(){ return slotId;}
    public boolean getIsActive(){ return isActive;}
    public LocalTime getEntryTime(){ return entryTime;}

}