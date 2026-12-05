package com.prachita.lld.problems.parkinglot.service;

import java.util.Optional;
import java.util.UUID;

import com.prachita.lld.problems.parkinglot.domain.ParkingSlot;
import com.prachita.lld.problems.parkinglot.enums.SlotType;
import com.prachita.lld.problems.parkinglot.repository.SlotRepository;

/**
 * SlotService
 */
public class SlotService {

    private SlotRepository slotRepository;

    public SlotService(SlotRepository slotRepository){
        this.slotRepository = slotRepository;
    }

    public Optional<ParkingSlot> allocateSlot(SlotType vehicleType){
        
        System.out.println("Allocating Slot for vehicle type:"+vehicleType);

        Optional<ParkingSlot> slot = slotRepository.allocateSlot(vehicleType);

        if(slot.isPresent()){
            System.out.println("Slot Allocated sucessfully: "+ slot.get().getId());
        }
        else{
            System.out.println("No slots available for vehicle type: "+ vehicleType);
        }

        return slot;
    }
}