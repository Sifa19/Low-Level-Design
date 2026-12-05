
package com.prachita.lld.problems.parkinglot.dto;

import java.util.UUID;

/**
 * EntryResult
 */

public class EntryResult {

    private final boolean success;
    private final UUID slotId;
    private final UUID ticketId;
    private final String message;

    public EntryResult(boolean success,UUID slotId,UUID ticketId,String message){
        this.ticketId = ticketId;
        this.success = success;
        this.slotId = slotId;
        this.message = message;
    }

    public boolean isSucess(){ return success;}
    public UUID getSlotId(){ return slotId;}
    public UUID getTicketId(){ return ticketId;}
    public String getMessage(){ return message;}

}