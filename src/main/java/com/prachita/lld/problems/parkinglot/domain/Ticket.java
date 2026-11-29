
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
}