package com.prachita.lld.problems.parkinglot.service;

import java.util.UUID;

import com.prachita.lld.problems.parkinglot.domain.Ticket;
import com.prachita.lld.problems.parkinglot.domain.Vehicle;
import com.prachita.lld.problems.parkinglot.repository.TicketRepository;

/**
 * TicketService
 */
public class TicketService {

    private  TicketRepository ticketRepository;

    public TicketService(TicketRepository ticketRepository){
        this.ticketRepository = ticketRepository;
    }

    public Ticket generateTicket(Vehicle vehicle, UUID slotId){
        System.out.println("Generationg Ticket for vehicle" + vehicle.getLicensePlate());

        Ticket ticket = new Ticket(vehicle.getId(),slotId);
        ticketRepository.save(ticket);

        System.out.println("Ticket Generated sucessfully"+ ticket.getId());

        return ticket;
        
    }
}