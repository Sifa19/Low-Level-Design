package com.prachita.lld.problems.parkinglot.controller;

import java.util.Optional;
import java.util.UUID;

import com.prachita.lld.problems.parkinglot.domain.Ticket;
import com.prachita.lld.problems.parkinglot.domain.Vehicle;
import com.prachita.lld.problems.parkinglot.dto.EntryResult;
import com.prachita.lld.problems.parkinglot.enums.SlotType;
import com.prachita.lld.problems.parkinglot.service.SlotService;
import com.prachita.lld.problems.parkinglot.service.TicketService;

/**
 * EntryController
 */
public class EntryController {

    private final SlotService slotService;
    private final TicketService ticketService;

    public EntryController(SlotService slotService,TicketService ticketService){
        this.slotService = slotService;
        this.ticketService = ticketService;
    }


    public EntryResult enterVehicle(String licensePlate, SlotType vehicleType){

        try{

            Vehicle vehicle = new Vehicle(licensePlate,vehicleType);
            System.out.println("Vehicle registered: "+vehicle.getId());

            Optional<UUID> slotId = slotService.allocateSlot(vehicleType)
                    .map(slot -> slot.getId());

            if(slotId.isEmpty()){
                return new EntryResult(false,null,vehicle.getId(),"No available slots for vehicle type: "+vehicle.getVehicleType());
            }

            Ticket ticket = ticketService.generateTicket(vehicle,slotId.get());

            System.out.println("Vehicle entry sucessful - Ticket:"+ ticket.getId()+"");

            return new EntryResult(true,slotId.get(),ticket.getId(),"Entry Sucessfull");

        }
        catch(Exception ex){
            System.out.println("Vehicle entry failed: "+ ex.getMessage());
            return new EntryResult(false,null,null,ex.getMessage());
        }
    }

    
}